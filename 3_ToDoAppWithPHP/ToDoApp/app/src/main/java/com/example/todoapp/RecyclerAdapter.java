package com.example.todoapp;

import static android.content.Context.MODE_PRIVATE;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class RecyclerAdapter extends RecyclerView.Adapter<RecyclerAdapter.ViewHolder> {
    private Context context;
    private List<ListItem> listItems ;
    User user = new User();
    Handler handler = new Handler(Looper.getMainLooper());

    public RecyclerAdapter(Context context, List<ListItem> listItems){
        this.context = context;
        this.listItems = listItems;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.recycler_item_layout, viewGroup, false);
        ViewHolder holder = new ViewHolder(view);
        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, @SuppressLint("RecyclerView") int position) {
        holder.txt_task.setText(listItems.get(position).getTask());
        holder.txt_time.setText(listItems.get(position).getTime());
        holder.txt_date.setText(listItems.get(position).getDate());
        holder.delete.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (buttonView.isChecked()){
                    deleteTask(listItems.get(position).getId(), new User.UserCallback() {
                        @Override
                        public void onSuccess() {
                            handler.post(new Runnable() {
                                @Override
                                public void run() {
                                    listItems.remove(position);
                                    notifyItemRemoved(position);
                                    Toast.makeText(context, "Deleted", Toast.LENGTH_SHORT).show();
                                }
                            });
                        }

                        @Override
                        public void onFailure(String errorMessage) {
                            handler.post(new Runnable() {
                                @Override
                                public void run() {
                                    Toast.makeText(context, errorMessage, Toast.LENGTH_SHORT).show();
                                }
                            });
                        }
                    });
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return listItems.size();
    }

    public void updateTask(ListItem listItem, User.UserCallback callBack){
        user.getExecutor().execute(new Runnable(){
            @Override
            public void run(){
                HttpURLConnection httpURLConnection = null;
                try{
                    URL url = new URL("http://todo.tmsrct.com:81/api/v1/edit");
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setRequestMethod("PUT");
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    httpURLConnection.setRequestProperty("Accept", "application/json");
                    httpURLConnection.setDoOutput(true);

                    JSONObject jsonObject = new JSONObject();
                    jsonObject.put("list", listItem.getTask());
                    jsonObject.put("id", listItem.getId());
                    SharedPreferences sp = context.getSharedPreferences("shared_prefs", MODE_PRIVATE);
                    String token = sp.getString("token_id", "");
                    jsonObject.put("token", token);

                    httpURLConnection.getOutputStream().write(jsonObject.toString().getBytes(StandardCharsets.UTF_8));
                    String responseMessage = httpURLConnection.getResponseMessage();

                    if (responseMessage.equals("modify")){
                        callBack.onSuccess();
                    }else {
                        callBack.onFailure(responseMessage);
                    }

                }catch (Exception e){
                    callBack.onFailure("Network Error: " + e.getMessage());
                }
            }
        });
    }

    public void deleteTask(Long id, User.UserCallback callBack){
        user.getExecutor().execute(new Runnable() {
            @Override
            public void run() {
                HttpURLConnection httpURLConnection = null;
                try{
                    SharedPreferences sp = context.getSharedPreferences("shared_prefs", MODE_PRIVATE);
                    String token = sp.getString("token_id", "");
                    URL url = new URL("http://todo.tmsrct.com:81/api/v1/view/delete/" + id + "/" +  token);
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setRequestMethod("POST");

                    String responseMessage = httpURLConnection.getResponseMessage();

                    if (responseMessage.equals("deleted")){
                        BufferedReader reader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                        StringBuilder builder = new StringBuilder();
                        String line;
                        while ((line = reader.readLine()) != null){
                            builder.append(line);
                        }
                        callBack.onSuccess();
                    }else {
                        callBack.onFailure(responseMessage);
                    }
                }catch (Exception e){
                    callBack.onFailure("Network Error: " + e.getMessage());
                }
            }
        });
    }

    public void getListItems(List<ListItem> lists){
        this.listItems = lists;
        notifyDataSetChanged();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txt_task, txt_date, txt_time;
        CheckBox delete;
        ImageView update;
        EditText edt_update_task;
        Button btn_update;

        public ViewHolder(View itemView){
            super(itemView);
            txt_task = itemView.findViewById(R.id.txt_task);
            delete = itemView.findViewById(R.id.delete);
            update = itemView.findViewById(R.id.update);
            txt_date = itemView.findViewById(R.id.txt_date);
            txt_time = itemView.findViewById(R.id.txt_time);
            edt_update_task = itemView.findViewById(R.id.edt_update_task);
            btn_update = itemView.findViewById(R.id.btn_update);

            update.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Dialog dialog = new Dialog(context);
                    dialog.setContentView(R.layout.update_dialog);
                    dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                    dialog.setCancelable(true);
                    edt_update_task = dialog.findViewById(R.id.edt_update_task);
                    btn_update = dialog.findViewById(R.id.btn_update);

                    btn_update.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            dialog.dismiss();
                            ListItem item = new ListItem(listItems.get(getAdapterPosition()).getId(), edt_update_task.getText().toString());
                            updateTask(item, new User.UserCallback() {
                                @Override
                                public void onSuccess() {
                                    handler.post(new Runnable() {
                                        @Override
                                        public void run() {
                                            listItems.get(getAdapterPosition()).setTask(edt_update_task.getText().toString());
                                            notifyItemChanged(getAdapterPosition());
                                            delete.setChecked(false);
                                            Toast.makeText(context, "Updated", Toast.LENGTH_SHORT).show();
                                        }
                                    });
                                }

                                @Override
                                public void onFailure(String errorMessage) {
                                    handler.post(new Runnable() {
                                        @Override
                                        public void run() {
                                            Toast.makeText(context, errorMessage, Toast.LENGTH_SHORT).show();
                                        }
                                    });
                                }
                            });
                        }
                    });
                    dialog.show();
                }
            });
        }
    }
}
