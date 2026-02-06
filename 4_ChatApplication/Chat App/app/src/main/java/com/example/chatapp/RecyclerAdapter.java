package com.example.chatapp;

import static android.content.Context.MODE_PRIVATE;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import org.json.JSONObject;

import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RecyclerAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private Context context;
    private ArrayList<TextMessage> messageArrayList;
    Handler handler = new Handler(Looper.getMainLooper());
    User user = new User();

    private final int SENDER = 0;
    private final int RECEIVER = 1;

    public RecyclerAdapter(Context context, ArrayList<TextMessage> messageArrayList) {
        this.context = context;
        this.messageArrayList = messageArrayList;
    }

    @Override
    public int getItemViewType(int position) {
        SharedPreferences sp1 = context.getSharedPreferences("shared_pref", MODE_PRIVATE);
        int userId1 = sp1.getInt("regId", 0);
        TextMessage textMessage = messageArrayList.get(position);
        SharedPreferences sp2 = context.getSharedPreferences("shared_preferneces", MODE_PRIVATE);
        String receiverName = sp2.getString("ReceiverName", "");
        if ((textMessage.getUserId() == (userId1)) && (textMessage.getReceiverName().equals(receiverName))){
            return SENDER;
        }else {
            return RECEIVER;
        }
    }

    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;
        if (viewType == SENDER){
            view = LayoutInflater.from(parent.getContext()).inflate(R.layout.recycler_item_layout, parent, false);
            ViewHolder holder = new ViewHolder(view);
            return holder;
        } else {
            view = LayoutInflater.from(parent.getContext()).inflate(R.layout.receiver_messages_layout, parent, false);
            ReceiverViewHolder holder = new ReceiverViewHolder(view);
            return holder;
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof ViewHolder){
            ViewHolder sender_holder = (ViewHolder) holder;
            sender_holder.text_message.setText(messageArrayList.get(position).getMessage());
            sender_holder.sender_dt.setText(messageArrayList.get(position).getChattedDT());
        } else if (holder instanceof ReceiverViewHolder) {
            ReceiverViewHolder receiver_holder = (ReceiverViewHolder) holder;
            receiver_holder.receiver_messages.setText(messageArrayList.get(position).getMessage());
            receiver_holder.receiver_dt.setText(messageArrayList.get(position).getChattedDT());
        }
    }

    public int getItemCount() {
        return messageArrayList.size();
    }

    public void getMessages(ArrayList<TextMessage> messagesList) {
        this.messageArrayList = messagesList;
        notifyDataSetChanged();
    }

    public void delete(int chatId, User.UserCallback callback) {
        user.getExecutorService().execute(new Runnable() {
            @Override
            public void run() {
                HttpURLConnection httpURLConnection = null;
                try{
                    String url = "http://34.205.202.244:8080/users/delete";
                    Uri.Builder builder = Uri.parse(url).buildUpon();
                    builder.appendQueryParameter("chatId", String.valueOf(chatId));
                    String urlString = builder.build().toString();
                    URL Url = new URL(urlString);
                    httpURLConnection = (HttpURLConnection) Url.openConnection();
                    httpURLConnection.setRequestMethod("POST"); // should use delete
                    httpURLConnection.setDoOutput(true);

                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == HttpURLConnection.HTTP_OK){
                        callback.onSuccess();
                    }else {
                        callback.onFailure(String.valueOf(responseCode));
                    }
                }catch (Exception e){
                    callback.onFailure(e.getMessage());
                }finally {
                    httpURLConnection.disconnect();
                }
            }
        });
    }

    public void updateMessage(TextMessage textMessage, User.UserCallback callback){
        user.getExecutorService().execute(new Runnable() {
            @Override
            public void run() {
                HttpURLConnection httpURLConnection = null;
                try{
                    URL url = new URL("http://34.205.202.244:8080/users/update");
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setRequestMethod("PUT");
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    httpURLConnection.setDoOutput(true);

                    JSONObject jsonObject = new JSONObject();
                    jsonObject.put("message", textMessage.getMessage());
                    jsonObject.put("chatId", textMessage.getChatId());

                    httpURLConnection.getOutputStream().write(jsonObject.toString().getBytes(StandardCharsets.UTF_8));

                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == HttpURLConnection.HTTP_OK){
                        callback.onSuccess();
                    }
                }catch (Exception e){
                    callback.onFailure(e.getMessage());
                }finally {
                    httpURLConnection.disconnect();
                }
            }
        });
    }

    public class ReceiverViewHolder extends RecyclerView.ViewHolder{
        TextView receiver_messages, receiver_dt;

        public ReceiverViewHolder(View itemView){
            super(itemView);
            receiver_messages = itemView.findViewById(R.id.textView_receiver);
            receiver_dt = itemView.findViewById(R.id.date);
        }
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView text_message;
        TextView sender_dt;
        RelativeLayout relativeLayout;
        EditText edt_update_message;
        Button btn_update_message;

        public ViewHolder(View itemView) {
            super(itemView);
            text_message = itemView.findViewById(R.id.textView_sender);
            sender_dt = itemView.findViewById(R.id.date);
            relativeLayout = itemView.findViewById(R.id.relativeLayout);

            relativeLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    PopupMenu popupMenu = new PopupMenu(context.getApplicationContext(), v);
                    popupMenu.getMenuInflater().inflate(R.menu.pop_menu, popupMenu.getMenu());
                    popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                        @Override
                        public boolean onMenuItemClick(MenuItem item) {
                            if (item.getItemId() == R.id.edit){ // update part
                                Dialog dialog = new Dialog(context);
                                dialog.setContentView(R.layout.update_message_layout);
                                dialog.getWindow().setLayout(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
                                edt_update_message = dialog.findViewById(R.id.edt_update_message);
                                btn_update_message = dialog.findViewById(R.id.btn_update);
                                btn_update_message.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View v) {
                                        String update_message = edt_update_message.getText().toString();
                                        TextMessage textMessage = new TextMessage(update_message, messageArrayList.get(getAdapterPosition()).getChatId());
                                        updateMessage(textMessage, new User.UserCallback() {
                                            @Override
                                            public void onSuccess() {
                                                handler.post(new Runnable() {
                                                    @Override
                                                    public void run() {
                                                        messageArrayList.get(getAdapterPosition()).setMessage(update_message);
                                                        notifyItemChanged(getAdapterPosition());//----
                                                        Toast.makeText(context, "Updated", Toast.LENGTH_SHORT).show();
                                                        dialog.dismiss();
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
                                return true;

                            } else if (item.getItemId() == R.id.delete) { // delete part
                                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                                builder.setMessage("Do you want to delete this message ?");
                                builder.setPositiveButton("YES", new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        delete(messageArrayList.get(getAdapterPosition()).getChatId(), new User.UserCallback() {
                                            @Override
                                            public void onSuccess() {
                                                handler.post(new Runnable() {
                                                    @Override
                                                    public void run() {
                                                        messageArrayList.remove(getAdapterPosition());
                                                        notifyItemRemoved(getAdapterPosition()); // ------
                                                        Toast.makeText(context, "deleted", Toast.LENGTH_SHORT).show();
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
                                        dialog.dismiss();
                                    }
                                });
                                builder.setNegativeButton("NO", new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        dialog.dismiss();
                                    }
                                });
                                builder.show();
                                return true;
                            }else {
                                Toast.makeText(context, "Invalid", Toast.LENGTH_SHORT).show();
                                return false;
                            }
                        }
                    });
                    popupMenu.show();
                }
            });
        }
    }
}

