package com.example.todoapp;

import static android.widget.LinearLayout.VERTICAL;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class MainActivity extends AppCompatActivity {
    LinearLayout parentLayout, titleLayout, textLayout, imageLayout;
    TextView txt_explore;
    String ua;
    User user = new User();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        setTitleLayout();
        setImageLayout();
        setTextLayout();
        setParentLayout();
        setContentView(parentLayout);

        txt_explore.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                already_exist(ua, new User.CheckUserCallBack() {
                    @Override
                    public void onSuccess() {
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                Toast.makeText(MainActivity.this, "Welcome to TODO", Toast.LENGTH_SHORT).show();
                            }
                        });

                    }

                    @Override
                    public void onFailure(String errorMessage) {
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                Toast.makeText(MainActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
                            }
                        });
                    }
                });
            }
        });
    }

    private void already_exist(String ua, User.CheckUserCallBack callBack){
        user.getExecutor().execute(new Runnable() {
            @Override
            public void run() {
                HttpURLConnection httpURLConnection = null;
                try {
                    URL url = new URL("http://todo.tmsrct.com:81/api/v1/already_exist");
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    httpURLConnection.setRequestProperty("Accept", "application/json");
                    httpURLConnection.setDoOutput(true);

                    JSONObject jsonObject = new JSONObject();
                    jsonObject.put("ua", ua);

                    httpURLConnection.getOutputStream().write(jsonObject.toString().getBytes(StandardCharsets.UTF_8));

                    BufferedReader reader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                    StringBuilder builder = new StringBuilder();
                    String line ;
                    while ((line = reader.readLine()) != null){
                        builder.append(line);
                    }

                    String responseMessage = httpURLConnection.getResponseMessage();

                    if (responseMessage.equals("login")) {
                        callBack.onSuccess();
                        startActivity(new Intent(MainActivity.this, LoginActivity.class));
                    } else if (responseMessage.equals("chat")) {
                        startActivity(new Intent(MainActivity.this, HomeActivity.class));
                    } else {
                        Toast.makeText(MainActivity.this, "Something went wrong....", Toast.LENGTH_SHORT).show();
                    }
                } catch (Exception e) {
                    callBack.onFailure(e.getMessage());
                } finally {
                    if (httpURLConnection != null){
                        httpURLConnection.disconnect();
                    }
                }
            }
        });
    }

    private void setTitleLayout(){
        titleLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(40, 250, 40, 0);
        titleLayout.setLayoutParams(layoutParams);
        titleLayout.setGravity(Gravity.CENTER);
        titleLayout.setOrientation(VERTICAL);

        TextView txt_title = new TextView(this);
        txt_title.setText(R.string.to_do_application);
        txt_title.setTypeface(Typeface.DEFAULT_BOLD);
        txt_title.setTextSize(24);
        txt_title.setGravity(Gravity.CENTER);
        txt_title.setBackgroundColor(getResources().getColor(R.color.lblue));
        txt_title.setTextColor(getResources().getColor(R.color.violet));

        titleLayout.addView(txt_title);
    }

    private void setImageLayout(){
        imageLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(0, 0, 0, 0);
        imageLayout.setLayoutParams(layoutParams);
        imageLayout.setGravity(Gravity.CENTER);
        imageLayout.setOrientation(VERTICAL);

        ImageView imageView = new ImageView(this);
        imageView.setImageResource(R.drawable.img_1);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);

        titleLayout.addView(imageView);
    }

    private void setTextLayout(){
        textLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(120, 100, 120, 0);
        textLayout.setLayoutParams(layoutParams);
        textLayout.setGravity(Gravity.CENTER);
        textLayout.setOrientation(VERTICAL);

        txt_explore = new TextView(this);
        txt_explore.setText(R.string.explore);
        txt_explore.setTypeface(Typeface.DEFAULT_BOLD);
        txt_explore.setTextSize(20);
        txt_explore.setPadding(10,10,10,10);
        txt_explore.setGravity(Gravity.CENTER);
        txt_explore.setTextColor(getResources().getColor(R.color.white));
        txt_explore.setBackgroundColor(getResources().getColor(R.color.violet));
        textLayout.addView(txt_explore);
    }

    private void setParentLayout(){
        parentLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(0, 0, 0, 0);
        parentLayout.setLayoutParams(layoutParams);
        parentLayout.setOrientation(VERTICAL);

        parentLayout.addView(titleLayout);
        parentLayout.addView(imageLayout);
        parentLayout.addView(textLayout);
    }
}