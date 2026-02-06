package com.example.chatapp;

import android.app.Dialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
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
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MessageActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    RecyclerAdapter adapter;
    ArrayList<TextMessage> sent_messagesList;
    EditText edt_message, edt_mobile_number;
    ImageView btn_send_message, btn_logout, btn_back;
    User user = new User();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_message);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        recyclerView = findViewById(R.id.recyclerView);
        edt_message = findViewById(R.id.edt_message);
        edt_mobile_number = findViewById(R.id.edt_mobile);
        btn_send_message = findViewById(R.id.btn_message_send);
        btn_logout = findViewById(R.id.log_out);
        btn_back = findViewById(R.id.back_arrow);
        sent_messagesList = new ArrayList<>();
        adapter = new RecyclerAdapter(this, sent_messagesList);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        Dialog dialog = new Dialog(this);

        dialog.setContentView(R.layout.message_user_layout);
        dialog.getWindow().setLayout(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        EditText edt_message_user = dialog.findViewById(R.id.edt_mesg_username);
        Button btn_message_user = dialog.findViewById(R.id.btn_username_mesg);

        btn_message_user.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String receiver_username = edt_message_user.getText().toString();
                selectReceiverName(receiver_username, new User.UserCallback() {
                    @Override
                    public void onSuccess() {
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                edt_mobile_number.setText(receiver_username);
                                Toast.makeText(MessageActivity.this, "Message to " + receiver_username, Toast.LENGTH_SHORT).show();
                                dialog.dismiss();
                                SharedPreferences sp1 = getSharedPreferences("shared_pref", MODE_PRIVATE);
                                int regId = sp1.getInt("regId", 0);

                                SharedPreferences sp2 = getSharedPreferences("shared_preferneces", MODE_PRIVATE);
                                SharedPreferences.Editor editor = sp2.edit();
                                editor.putString("ReceiverName", receiver_username);
                                editor.commit();

                                SharedPreferences sharedPreferences = getSharedPreferences("shared_prefs", MODE_PRIVATE);
                                int userId2 = sharedPreferences.getInt("userId2", 0);

                                SharedPreferences sp = getSharedPreferences("shared_prefe", MODE_PRIVATE);
                                String username = sp.getString("username", "");

                                displayMessages(regId, userId2, username, edt_mobile_number.getText().toString(), new User.GetUserCallback() {
                                    @Override
                                    public void onSuccess(List<TextMessage> users) {
                                        runOnUiThread(new Runnable() {
                                            @Override
                                            public void run() {
                                                adapter.getMessages(sent_messagesList);
                                                recyclerView.scrollToPosition(sent_messagesList.size() -1);
                                            }
                                        });
                                    }

                                    @Override
                                    public void onFailure(String errorMessage) {
                                        runOnUiThread(new Runnable() {
                                            @Override
                                            public void run() {
                                                Toast.makeText(MessageActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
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
                                Toast.makeText(MessageActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
                            }
                        });
                    }
                });
            }
        });
        dialog.show();

        btn_logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences sp = getSharedPreferences("shared_pref", MODE_PRIVATE);
                int regId = sp.getInt("regId", 0);
                logoutUser(regId, new User.UserCallback() {
                    @Override
                    public void onSuccess() {
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                Toast.makeText(MessageActivity.this, "Logged out Successfully", Toast.LENGTH_SHORT).show();
                                startActivity(new Intent(MessageActivity.this, MainActivity.class));
                            }
                        });
                    }

                    @Override
                    public void onFailure(String errorMessage) {
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                Toast.makeText(MessageActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
                            }
                        });
                    }
                });
            }
        });

        btn_send_message.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    String text_message = edt_message.getText().toString();
                    SharedPreferences sp1 = getSharedPreferences("shared_pref", MODE_PRIVATE);
                    int regId = sp1.getInt("regId", 0);

                    if (text_message.isEmpty()) {
                        Toast.makeText(MessageActivity.this, "Please enter the message. Text box can't be empty", Toast.LENGTH_SHORT).show();
                        return;
                    }else {
                        TextMessage textMessage = new TextMessage(text_message, edt_message_user.getText().toString(), regId);
                        saveMessage(textMessage, new User.UserCallback() {
                            @Override
                            public void onSuccess() {
                                runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        Toast.makeText(MessageActivity.this, "Message sent successfully", Toast.LENGTH_SHORT).show();
                                        edt_message.setText("");

                                        SharedPreferences sharedPreferences = getSharedPreferences("shared_prefs", MODE_PRIVATE);
                                        int userId2 = sharedPreferences.getInt("userId2", 0);

                                        SharedPreferences sp = getSharedPreferences("shared_prefe", MODE_PRIVATE);
                                        String username = sp.getString("username", "");

                                        SharedPreferences sharedPreferences1 = getSharedPreferences("Shared_Preferences", MODE_PRIVATE);
                                        SharedPreferences.Editor editor = sharedPreferences1.edit();
                                        editor.putInt("userId1", regId);
                                        editor.putInt("userId2", userId2);
                                        editor.commit();

                                        displayMessages(regId, userId2, username, edt_mobile_number.getText().toString(), new User.GetUserCallback() {
                                            @Override
                                            public void onSuccess(List<TextMessage> users) {
                                                runOnUiThread(new Runnable() {
                                                    @Override
                                                    public void run() {
                                                        adapter.getMessages(sent_messagesList);
                                                        recyclerView.scrollToPosition(sent_messagesList.size() -1);
                                                    }
                                                });
                                            }

                                            @Override
                                            public void onFailure(String errorMessage) {
                                                runOnUiThread(new Runnable() {
                                                    @Override
                                                    public void run() {
                                                        Toast.makeText(MessageActivity.this, "Failed to load: " + errorMessage, Toast.LENGTH_SHORT).show();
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
                                        Toast.makeText(MessageActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
                                    }
                                });
                            }
                        });
                    }
                }catch (Exception e){
                    Toast.makeText(MessageActivity.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                    e.printStackTrace();
                }
            }
        });

        btn_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MessageActivity.this, MainActivity.class));
            }
        });

    }

    public void selectReceiverName(String receiverName, User.UserCallback callback){
        user.getExecutorService().execute(new Runnable() {
            @Override
            public void run() {
                HttpURLConnection httpURLConnection = null;
                try {
                    URL url = new URL("http://34.205.202.244:8080/users/selectReceiverName");
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    httpURLConnection.setRequestProperty("Accept", "application/json");
                    httpURLConnection.setDoOutput(true);

                    JSONObject jsonObject = new JSONObject();
                    jsonObject.put("receiverName", receiverName);

                    httpURLConnection.getOutputStream().write(jsonObject.toString().getBytes(StandardCharsets.UTF_8));

                    int responseCode = httpURLConnection.getResponseCode();

                    if (responseCode == HttpURLConnection.HTTP_OK){
                        BufferedReader reader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                        StringBuilder builder = new StringBuilder();
                        String line;
                        while ((line = reader.readLine()) != null){
                            builder.append(line);
                        }

                        SharedPreferences sharedPreferences = getSharedPreferences("shared_prefs", MODE_PRIVATE);
                        SharedPreferences.Editor editor = sharedPreferences.edit();
                        editor.putInt("userId2", Integer.parseInt(builder.toString()));
                        editor.commit();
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

    public void logoutUser(int regId, User.UserCallback callback){
        user.getExecutorService().execute(new Runnable(){
            @Override
            public void run(){
                HttpURLConnection httpURLConnection = null;
                try {
                    URL url = new URL("http://34.205.202.244:8080/users/logout");
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setRequestMethod("PUT");
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    httpURLConnection.setDoOutput(true);

                    JSONObject jsonObject = new JSONObject();
                    jsonObject.put("regId", regId);
                    httpURLConnection.getOutputStream().write(jsonObject.toString().getBytes(StandardCharsets.UTF_8));

                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == HttpURLConnection.HTTP_OK){
                        callback.onSuccess();
                    }else {
                        callback.onFailure("Error: " + responseCode);
                    }
                }catch (Exception e){
                    callback.onFailure("Network Error: " + e.getMessage());
                }finally {
                    httpURLConnection.disconnect();
                }
            }
        });
    }

    public void saveMessage(TextMessage textMessage, User.UserCallback callback){
        user.getExecutorService().execute(new Runnable() {
            @Override
            public void run() {
                HttpURLConnection httpURLConnection = null;
                try {
                    URL url = new URL("http://34.205.202.244:8080/users/insertMessage");
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    httpURLConnection.setDoOutput(true);

                    JSONObject jsonObject = new JSONObject();
                    jsonObject.put("receiverName", textMessage.getReceiverName());
                    jsonObject.put("message", textMessage.getMessage());
                    jsonObject.put("userId", textMessage.getUserId());

                    TextMessage textMessage1 = new TextMessage(textMessage.getReceiverName(), textMessage.getMessage(), textMessage.getUserId());
                    textMessage1.getUserId();

                    httpURLConnection.getOutputStream().write(jsonObject.toString().getBytes(StandardCharsets.UTF_8));

                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == HttpURLConnection.HTTP_OK){
                        callback.onSuccess();
                    }else {
                        callback.onFailure("Error: " + responseCode);
                    }
                }catch (Exception e){
                    callback.onFailure("Network Error: " + e.getMessage());
                }finally {
                    httpURLConnection.disconnect();
                }
            }
        });
    }

    public void displayMessages(int userId1, int userId2, String rec1, String rec2, User.GetUserCallback callback) {
        user.getExecutorService().execute(new Runnable() {
            @Override
            public void run() {
                HttpURLConnection httpURLConnection = null;
                try {
                    String Url = "http://34.205.202.244:8080/users/getAllMessages";
                    Uri.Builder builder = Uri.parse(Url).buildUpon();
                    builder.appendQueryParameter("userId1", String.valueOf(userId1));
                    builder.appendQueryParameter("userId2", String.valueOf(userId2));
                    builder.appendQueryParameter("rec1", String.valueOf(rec1));
                    builder.appendQueryParameter("rec2", String.valueOf(rec2));
                    String urlString = builder.build().toString();
                    URL url = new URL(urlString);
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setRequestProperty("Accept", "application/json");

                    int responseCode = httpURLConnection.getResponseCode();

                    if (responseCode == HttpURLConnection.HTTP_OK) {
                        BufferedReader reader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                        StringBuilder builder_response = new StringBuilder();
                        String line;
                        while ((line = reader.readLine()) != null) {
                            builder_response.append(line);
                        }
                        String response = builder_response.toString();

                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                try {
                                    JSONArray jsonArray = new JSONArray(response);
                                    sent_messagesList.clear();
                                    for (int i = 0; i < jsonArray.length(); i++) {
                                        JSONObject jsonObject = jsonArray.getJSONObject(i);
                                        int chatId = jsonObject.optInt("chatId");
                                        SharedPreferences sp = getSharedPreferences("shared_prefs", MODE_PRIVATE);
                                        SharedPreferences.Editor editor = sp.edit();
                                        editor.putInt("chatID", chatId);
                                        editor.commit();
                                        String message = jsonObject.optString("message");
                                        String receiverName = jsonObject.optString("receiverName");
                                        int userId = jsonObject.optInt("userId");
                                        String chatted_dt = jsonObject.optString("chattedDT");
                                        TextMessage contents = new TextMessage(chatId, message,receiverName, userId, chatted_dt);
                                        sent_messagesList.add(contents);
                                    }
                                    adapter.getMessages(sent_messagesList);
                                    adapter.notifyItemInserted(sent_messagesList.size() - 1);
                                   // recyclerView.scrollToPosition(sent_messagesList.size() - 1);
                                    callback.onSuccess(sent_messagesList);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        });
                    } else {
                        callback.onFailure(String.valueOf(responseCode));
                    }
                } catch (Exception e) {
                    callback.onFailure("Network Error: " + e.getMessage());
                } finally {
                    httpURLConnection.disconnect();
                }
            }
        });
    }
}
