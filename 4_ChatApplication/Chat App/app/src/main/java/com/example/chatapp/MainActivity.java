package com.example.chatapp;

import static android.widget.LinearLayout.HORIZONTAL;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.text.InputType;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {
    LinearLayout parentLayout, usernameLayout, passwordLayout,phoneLayout, layoutButton, loginLinkLayout, imageLayout;
    Button btn_login;
    TextView txt_signUpLink, txt_forgot_password;
    EditText edt_login_username, edt_login_password;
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
        createImageLayout();
        createUsernameLayout();
        createPasswordLayout();
        createPhoneLayout();
        createLoginButton();
        createSignUpLinkLayout();
        createParentLayout();
        setContentView(parentLayout);

        btn_login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String password = edt_login_password.getText().toString();
                String username = edt_login_username.getText().toString();
                SharedPreferences sp = getSharedPreferences("shared_prefe", MODE_PRIVATE);
                SharedPreferences.Editor editor = sp.edit();
                editor.putString("username", username);
                editor.commit();

                if (password.isEmpty() || username.isEmpty()){
                    Toast.makeText(MainActivity.this, "Fields are empty", Toast.LENGTH_SHORT).show();
                } else {
                    loginUser(username, password, new User.LoginCallback() {
                        @Override
                        public void onSuccess(int regId) {
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    Toast.makeText(MainActivity.this, "Login Successful", Toast.LENGTH_SHORT).show();
                                    startActivity(new Intent(MainActivity.this, MessageActivity.class));
                                }
                            });
                        }

                        @Override
                        public void onFailure(String errorMessage) {
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    Toast.makeText(MainActivity.this, "Check Username and Password" + errorMessage, Toast.LENGTH_SHORT).show();
                                }
                            });
                        }
                    });
                }
            }
        });

        txt_forgot_password.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, ForgotPasswordActivity.class));
            }
        });

        txt_signUpLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, RegisterActivity.class));
            }
        });
    }

    public void loginUser(String username, String password, User.LoginCallback callback) {
        user.getExecutorService().execute(() -> {
            HttpURLConnection httpURLConnection = null;
            try {
                URL url = new URL("http://34.205.202.244:8080/users/login");
                httpURLConnection = (HttpURLConnection) url.openConnection();
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                httpURLConnection.setRequestProperty("Accept", "application/json");
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setDoInput(true);

                JSONObject jsonObject = new JSONObject();
                jsonObject.put("username", username);
                jsonObject.put("password", password);

                httpURLConnection.getOutputStream().write(jsonObject.toString().getBytes(StandardCharsets.UTF_8));

                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode == HttpURLConnection.HTTP_OK) {
                    try (BufferedReader buffer = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), StandardCharsets.UTF_8))) {
                        StringBuilder response = new StringBuilder();
                        String responseLine;
                        while ((responseLine = buffer.readLine()) != null) {
                            response.append(responseLine.trim());
                        }
                        JSONObject jsonResponse = new JSONObject(response.toString());
                        int regId = jsonResponse.getInt("regId");
                        SharedPreferences sp = getSharedPreferences("shared_pref", MODE_PRIVATE);
                        SharedPreferences.Editor editor = sp.edit();
                        editor.putInt("regId", regId);
                        editor.commit();
                        callback.onSuccess(regId);
                    }
                } else {
                    callback.onFailure(String.valueOf(responseCode));
                }
            } catch (Exception e) {
                callback.onFailure(e.getMessage());
            } finally {
                httpURLConnection.disconnect();
            }
        });
    }

    private void createImageLayout(){
        imageLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        imageLayout.setLayoutParams(layoutParams);
        layoutParams.setMargins(50, 0, 50, 20);
        imageLayout.setOrientation(LinearLayout.VERTICAL);
        imageLayout.setGravity(Gravity.CENTER);

        ImageView imageView = new ImageView(this);
        imageView.setImageDrawable(getResources().getDrawable(R.drawable.shot));
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(500, 500));

        TextView txt_title = new TextView(this);
        txt_title.setText(R.string.login_title);
        txt_title.setTextSize(18);
        txt_title.setGravity(Gravity.CENTER);
        txt_title.setTypeface(null, Typeface.BOLD);
        txt_title.setTextColor(getResources().getColor(R.color.violet));

        imageLayout.addView(imageView);
        imageLayout.addView(txt_title);
    }

    private void createUsernameLayout(){
        usernameLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        usernameLayout.setLayoutParams(layoutParams);
        layoutParams.setMargins(50, 40, 50, 20);
        usernameLayout.setOrientation(LinearLayout.VERTICAL);

        TextView txt_email = new TextView(this);
        txt_email.setText(R.string.username);
        txt_email.setTypeface(Typeface.DEFAULT_BOLD);
        txt_email.setTextColor(getResources().getColor(R.color.light_blue));
        txt_email.setTextSize(16);

        edt_login_username = new EditText(this);
        edt_login_username.setInputType(InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
        edt_login_username.setBackgroundResource(R.drawable.bg_file);
        edt_login_username.setTextColor(getColor(R.color.black));

        usernameLayout.addView(txt_email);
        usernameLayout.addView(edt_login_username);
    }

    private void createPasswordLayout(){
        passwordLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        passwordLayout.setLayoutParams(layoutParams);
        layoutParams.setMargins(50, 40, 50, 20);
        passwordLayout.setOrientation(LinearLayout.VERTICAL);

        TextView txt_password = new TextView(this);
        txt_password.setText(R.string.password);
        txt_password.setTextColor(getResources().getColor(R.color.light_blue));
        txt_password.setTypeface(Typeface.DEFAULT_BOLD);
        txt_password.setTextSize(16);

        edt_login_password = new EditText(this);
        edt_login_password.setInputType(InputType.TYPE_TEXT_VARIATION_PASSWORD);
        edt_login_password.setBackgroundResource(R.drawable.bg_file);
        edt_login_password.setTextColor(getColor(R.color.black));

        passwordLayout.addView(txt_password);
        passwordLayout.addView(edt_login_password);
    }

    private void createPhoneLayout(){
        phoneLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        phoneLayout.setLayoutParams(layoutParams);
        layoutParams.setMargins(50, 20, 50, 50);
        phoneLayout.setOrientation(LinearLayout.VERTICAL);

        txt_forgot_password = new TextView(this);
        txt_forgot_password.setText(R.string.forgot_password);
        txt_forgot_password.setTextColor(getResources().getColor(R.color.light_blue));
        txt_forgot_password.setTextSize(16);
        txt_forgot_password.setPadding(0,40, 0, 0);
        txt_forgot_password.setGravity(Gravity.END);

        phoneLayout.addView(txt_forgot_password);
    }

    public void createLoginButton(){
        layoutButton = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutButton.setLayoutParams(layoutParams);
        layoutButton.setOrientation(HORIZONTAL);
        layoutButton.setGravity(Gravity.CENTER);

        btn_login = new Button(this);
        btn_login.setText(R.string.login_btn);
        btn_login.setTextSize(16);
        btn_login.setTypeface(null, Typeface.BOLD);
        btn_login.setBackgroundResource(R.drawable.bg_border);
        btn_login.setTextColor(getResources().getColor(R.color.white));

        layoutButton.addView(btn_login);
    }

    private void createSignUpLinkLayout(){
        loginLinkLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        loginLinkLayout.setLayoutParams(layoutParams);
        layoutParams.setMargins(30, 30, 30, 20);
        loginLinkLayout.setOrientation(HORIZONTAL);
        loginLinkLayout.setGravity(Gravity.CENTER);

        TextView txt_login = new TextView(this);
        txt_login.setText(R.string.create_an_account);
        txt_login.setTextSize(17);
        txt_login.setTextColor(getResources().getColor(R.color.violet));

        txt_signUpLink = new TextView(this);
        txt_signUpLink.setText(R.string.signup_txt_btn);
        txt_signUpLink.setTextColor(getResources().getColor(R.color.light_blue));
        txt_signUpLink.setTextSize(17);
        txt_signUpLink.setTypeface(null, Typeface.BOLD);

        loginLinkLayout.addView(txt_login);
        loginLinkLayout.addView(txt_signUpLink);
    }

    public void createParentLayout(){
        parentLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        parentLayout.setLayoutParams(layoutParams);
        parentLayout.setBackgroundColor(getResources().getColor(R.color.white));
        layoutParams.setMargins(40, 110, 40, 0);
        parentLayout.setOrientation(LinearLayout.VERTICAL);
        parentLayout.addView(imageLayout);
        parentLayout.addView(usernameLayout);
        parentLayout.addView(passwordLayout);
        parentLayout.addView(phoneLayout);
        parentLayout.addView(layoutButton);
        parentLayout.addView(loginLinkLayout);
    }
}