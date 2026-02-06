package com.example.todoapp;

import static android.widget.LinearLayout.HORIZONTAL;
import static android.widget.LinearLayout.VERTICAL;
import android.app.Dialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends AppCompatActivity {
    RecyclerAdapter adapter;
    RecyclerView recyclerView;
    EditText edt_task;
    Button btn_add;
    List<ListItem> itemList;
    User user ;
    LinearLayout parentLayout, titleLayout, recyclerLayout, taskLayout;
    Button btn_add_task, btn_logout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        setTitleLayout();
        setRecyclerLayout();
        setTaskLayout();
        setParentLayout();
        setContentView(parentLayout);

        user = new User();
        itemList = new ArrayList<>();
        adapter = new RecyclerAdapter(this, itemList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        btn_add_task.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Dialog dialog = new Dialog(HomeActivity.this);
                dialog.setContentView(R.layout.add_task_layout);
                dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                edt_task = dialog.findViewById(R.id.edt_task);
                btn_add = dialog.findViewById(R.id.btn_add);

                btn_add.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (edt_task.getText().toString().isEmpty()) {
                            edt_task.setError("Please enter the task");
                        }else {
                            ListItem listItem = new ListItem(edt_task.getText().toString());
                            insert_task(listItem, new User.UserCallback() {
                                @Override
                                public void onSuccess() {
                                    runOnUiThread(new Runnable() {
                                        @Override
                                        public void run() {
                                            Toast.makeText(HomeActivity.this, "Successfully added", Toast.LENGTH_SHORT).show();
                                            edt_task.setText("");
                                            dialog.dismiss();
                                            getTaskItem(new User.GetUserCallback() {
                                                @Override
                                                public void onSuccess(List<ListItem> items) {
                                                    runOnUiThread(new Runnable() {
                                                        @Override
                                                        public void run() {
                                                            adapter.getListItems(items);
                                                            recyclerView.scrollToPosition(items.size() -1);
                                                            adapter.notifyDataSetChanged();
                                                            Toast.makeText(HomeActivity.this, "Loaded successfully", Toast.LENGTH_SHORT).show();
                                                        }
                                                    });
                                                }

                                                @Override
                                                public void onFailure(String errorMessage) {
                                                    runOnUiThread(new Runnable() {
                                                        @Override
                                                        public void run() {
                                                            Toast.makeText(HomeActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
                                                        }
                                                    });
                                                }
                                            });
                                        }
                                    });
                                }

                                @Override
                                public void onFailure(String errorMessage) {
                                    runOnUiThread(new Runnable() {
                                        @Override
                                        public void run() {
                                            Toast.makeText(HomeActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
                                        }
                                    });
                                }
                            });
                        }
                    }
                });
                dialog.show();
            }
        });

        btn_logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                logout(new User.UserCallback() {
                    @Override
                    public void onSuccess() {
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                Toast.makeText(HomeActivity.this, "Logout Successfully", Toast.LENGTH_SHORT).show();
                                startActivity(new Intent(HomeActivity.this, LoginActivity.class));
                            }
                        });
                    }

                    @Override
                    public void onFailure(String errorMessage) {
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                Toast.makeText(HomeActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
                            }
                        });
                    }
                });
            }
        });

        getTaskItem(new User.GetUserCallback() {
            @Override
            public void onSuccess(List<ListItem> items) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        adapter.getListItems(items);
                        recyclerView.scrollToPosition(items.size() -1);
                        Toast.makeText(HomeActivity.this, "Loaded successfully", Toast.LENGTH_SHORT).show();
                    }
                });
            }

            @Override
            public void onFailure(String errorMessage) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        Toast.makeText(HomeActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }

    private void logout(User.UserCallback callback){
        user.getExecutor().execute(new Runnable() {
            @Override
            public void run() {
                HttpURLConnection httpURLConnection = null;
                try {
                    URL url = new URL("http://todo.tmsrct.com:81/api/v1/logout");
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    httpURLConnection.setRequestProperty("Accept", "application/json");
                    httpURLConnection.setDoOutput(true);

                    SharedPreferences sp = getSharedPreferences("shared_prefs", MODE_PRIVATE);
                    String token = sp.getString("token_id", "");
                    JSONObject jsonObject = new JSONObject();
                    jsonObject.put("token", token);

                    httpURLConnection.getOutputStream().write(jsonObject.toString().getBytes(StandardCharsets.UTF_8));

                    String responseMessage = httpURLConnection.getResponseMessage();
                    if (responseMessage.equals("logout")){
                        BufferedReader reader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                        StringBuilder builder = new StringBuilder();
                        String line ;
                        while ((line = reader.readLine()) != null){
                            builder.append(line);
                        }
                        callback.onSuccess();
                    }else {
                        callback.onFailure(responseMessage);
                    }
                }catch (Exception e){
                    callback.onFailure("Network Error: " + e.getMessage());
                }finally {
                    httpURLConnection.disconnect();
                }
            }
        });
    }

    private void insert_task(ListItem task, User.UserCallback callback){
        user.getExecutor().execute(new Runnable() {
            @Override
            public void run() {
                HttpURLConnection httpURLConnection = null;
                try {
                    URL url = new URL("http://todo.tmsrct.com:81/api/v1/main/add");
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    httpURLConnection.setRequestProperty("Accept", "application/json");
                    httpURLConnection.setDoOutput(true);

                    JSONObject jsonObject = new JSONObject();
                    jsonObject.put("list", task.getTask());
                    SharedPreferences sp = getSharedPreferences("shared_prefs", MODE_PRIVATE);
                    String token = sp.getString("token_id", "");
                    jsonObject.put("token", token);

                    httpURLConnection.getOutputStream().write(jsonObject.toString().getBytes(StandardCharsets.UTF_8));

                    String responseMessage = httpURLConnection.getResponseMessage();
                    if (responseMessage.equals("Added")){
                        callback.onSuccess();
                    }else {
                        callback.onFailure(responseMessage);
                    }

                }catch (Exception e){
                    callback.onFailure(e.getMessage());
                }
            }
        });
    }

    public void getTaskItem(User.GetUserCallback callback){
        user.getExecutor().execute(new Runnable() {
            @Override
            public void run() {
                HttpURLConnection httpURLConnection = null;
                try {
                    URL url = new URL("http://todo.tmsrct.com:81/api/v1/view/view");
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Accept", "application/json");

                    SharedPreferences sp = getSharedPreferences("shared_prefs", MODE_PRIVATE);
                    String token = sp.getString("token_id", "");
                    JSONObject jsonObject1 = new JSONObject();
                    jsonObject1.put("token", token);

                    httpURLConnection.getOutputStream().write(jsonObject1.toString().getBytes(StandardCharsets.UTF_8));

                    String responseMessage = httpURLConnection.getResponseMessage();
                    if (responseMessage.equals("OK")) {
                        try (BufferedReader reader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()))) {
                            StringBuilder builder = new StringBuilder();
                            String line;
                            while ((line = reader.readLine()) != null) {
                                builder.append(line);
                            }

                            itemList.clear();
                            JSONArray jsonArray = new JSONArray(builder.toString());
                            for (int i = 0; i < jsonArray.length(); i++){
                                JSONObject jsonObject = jsonArray.getJSONObject(i);
                                JSONArray array = jsonObject.getJSONArray("content");
                                Long id = array.getLong(0);
                                String listName = array.getString(1);
                                String date = array.getString(2);
                                String time = array.getString(3);

                                ListItem item = new ListItem(id, listName, date, time);
                                itemList.add(item);
                            }

                            callback.onSuccess(itemList);

                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    } else {
                        callback.onFailure(responseMessage);
                    }
                } catch (Exception e) {
                    callback.onFailure("Network Error: " + e.getMessage());
                } finally {
                    httpURLConnection.disconnect();
                }
            }
        });
    }

    private void setParentLayout(){
        parentLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        layoutParams.setMargins(20, 100, 20, 20);
        parentLayout.setLayoutParams(layoutParams);
        parentLayout.setOrientation(VERTICAL);

        parentLayout.addView(titleLayout);
        parentLayout.addView(taskLayout);
        parentLayout.addView(recyclerLayout);
    }

    private void setTitleLayout(){
        titleLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(0, 70, 0, 0);
        titleLayout.setLayoutParams(layoutParams);
        titleLayout.setGravity(Gravity.CENTER);
        titleLayout.setOrientation(VERTICAL);

        TextView textView = new TextView(this);
        textView.setText(R.string.todo_list);
        textView.setTextSize(23);
        textView.setTextColor(getResources().getColor(R.color.blue));
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setGravity(Gravity.CENTER);

        titleLayout.addView(textView);
    }

    private void setRecyclerLayout(){
        recyclerLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(0, 40, 0, 150);
        recyclerLayout.setLayoutParams(layoutParams);
        recyclerLayout.setOrientation(VERTICAL);

        recyclerView = new RecyclerView(this);
        adapter = new RecyclerAdapter(this, itemList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        recyclerLayout.addView(recyclerView);
    }

    private void setTaskLayout(){
        taskLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(30, 20, 0, 0);
        taskLayout.setLayoutParams(layoutParams);
        taskLayout.setOrientation(HORIZONTAL);

        btn_add_task = new Button(this);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(160, 160);
        layoutParams2.setMargins(40, 0, 0, 0);
        btn_add_task.setLayoutParams(layoutParams2);
        btn_add_task.setBackgroundColor(getResources().getColor(R.color.lightblue));
        btn_add_task.setBackgroundResource(R.drawable.img_6);

        btn_logout = new Button(this);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(150, 150);
        layoutParams3.setMargins(550, 0, 40, 0);
        btn_logout.setLayoutParams(layoutParams3);
        btn_logout.setBackgroundResource(R.drawable.logout);

        taskLayout.addView(btn_add_task);
        taskLayout.addView(btn_logout);
    }

}