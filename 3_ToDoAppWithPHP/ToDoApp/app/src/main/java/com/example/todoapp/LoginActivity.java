package com.example.todoapp;

import static android.widget.LinearLayout.VERTICAL;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Bundle;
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
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class LoginActivity extends AppCompatActivity {
    LinearLayout  loginParentLayout, loginEmailLayout, loginPasswordLayout, loginLayout, loginButtonLayout, loginTitleLayout;
    EditText edt_loginEmail, edt_loginPassword;
    TextView txt_signUp;
    Button btn_login;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        setLoginTileLayout();
        setLoginEmailLayout();
        setLoginPasswordLayout();
        setLoginButtonLayout();
        setLoginLayout();
        setLoginParentLayout();
        setContentView(loginParentLayout);

        txt_signUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
            }
        });

        btn_login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = edt_loginEmail.getText().toString();
                String password = edt_loginPassword.getText().toString();
                User user = new User(email, password);

                login(user, new User.UserCallback() {
                    @Override
                    public void onSuccess() {
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                Toast.makeText(LoginActivity.this, "Login Successful", Toast.LENGTH_SHORT).show();
                                Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
                                startActivity(intent);
                            }
                        });
                    }

                    @Override
                    public void onFailure(String errorMessage) {
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                Toast.makeText(LoginActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
                            }
                        });
                    }
                });
            }
        });
    }

    private void login(User user, User.UserCallback callback){
        user.getExecutor().execute(new Runnable() {
            @Override
            public void run() {
                HttpURLConnection httpURLConnection = null;
                try {
                    URL url = new URL("http://todo.tmsrct.com:81/api/v1/login");
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    httpURLConnection.setRequestProperty("Accept", "application/json");
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setDoInput(true);

                    JSONObject jsonObject = new JSONObject();
                    jsonObject.put("email", user.getEmail());
                    jsonObject.put("password", user.getPassword());

                    httpURLConnection.getOutputStream().write(jsonObject.toString().getBytes(StandardCharsets.UTF_8));

                    String responseMessage = httpURLConnection.getResponseMessage();
                    if (responseMessage.equals("OK")) {
                        BufferedReader reader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                        StringBuilder builder = new StringBuilder();
                        String line;
                        while ((line = reader.readLine()) != null){
                            builder.append(line);
                        }
                        JSONObject jsonObject1 = new JSONObject(builder.toString());
                        String token = jsonObject1.optString("token");

                        if (!token.isEmpty()){
                            SharedPreferences sp = getSharedPreferences("shared_prefs", MODE_PRIVATE);
                            SharedPreferences.Editor editor = sp.edit();
                            editor.putString("token_id", token);
                            editor.commit();
                        }
                        callback.onSuccess();
                    } else {
                        callback.onFailure("Error: " + responseMessage);
                    }
                }catch (Exception e){
                    callback.onFailure(e.getMessage());
                }finally {
                    httpURLConnection.disconnect();
                }
            }
        });
    }

    private void setLoginParentLayout(){
        loginParentLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        loginParentLayout.setLayoutParams(layoutParams);
        layoutParams.setMargins(20, 100, 20, 0);
        loginParentLayout.setOrientation(VERTICAL);

        loginParentLayout.addView(loginTitleLayout);
        loginParentLayout.addView(loginEmailLayout);
        loginParentLayout.addView(loginPasswordLayout);
        loginParentLayout.addView(loginButtonLayout);
        loginParentLayout.addView(loginLayout);
    }

    private void setLoginTileLayout(){
        loginTitleLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(0, 80, 0, 0);
        loginTitleLayout.setLayoutParams(layoutParams);
        loginTitleLayout.setGravity(VERTICAL);
        loginTitleLayout.setGravity(Gravity.CENTER);

        TextView txt_title = new TextView(this);
        txt_title.setText(R.string.login_title);
        txt_title.setTextSize(25);
        txt_title.setTextColor(getResources().getColor(R.color.violet));
        txt_title.setTypeface(Typeface.DEFAULT_BOLD);

        loginTitleLayout.addView(txt_title);
    }

    private void setLoginEmailLayout(){
        loginEmailLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        loginEmailLayout.setLayoutParams(layoutParams);
        layoutParams.setMargins(70, 100, 70, 0);
        loginEmailLayout.setOrientation(VERTICAL);

        TextView txt_username = new TextView(this);
        txt_username.setText(R.string.email);
        txt_username.setTextSize(16);
        txt_username.setTypeface(Typeface.DEFAULT_BOLD);

        edt_loginEmail = new EditText(this);
        edt_loginEmail.setBackgroundResource(R.drawable.bg_file);
        edt_loginEmail.setPadding(20,20,20,20);

        loginEmailLayout.addView(txt_username);
        loginEmailLayout.addView(edt_loginEmail);
    }

    private void setLoginPasswordLayout(){
        loginPasswordLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        loginPasswordLayout.setLayoutParams(layoutParams);
        layoutParams.setMargins(70, 80, 70, 0);
        loginPasswordLayout.setOrientation(VERTICAL);

        TextView txt_password = new TextView(this);
        txt_password.setText(R.string.password);
        txt_password.setTextSize(16);
        txt_password.setTypeface(Typeface.DEFAULT_BOLD);

        edt_loginPassword = new EditText(this);
        edt_loginPassword.setBackgroundResource(R.drawable.bg_file);
        edt_loginPassword.setPadding(20,20,20,20);

        loginPasswordLayout.addView(txt_password);
        loginPasswordLayout.addView(edt_loginPassword);
    }

    private void setLoginButtonLayout(){
        loginButtonLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(0, 80, 0, 0);
        loginButtonLayout.setLayoutParams(layoutParams);
        loginButtonLayout.setGravity(VERTICAL);
        loginButtonLayout.setGravity(Gravity.CENTER);

        btn_login = new Button(this);
        btn_login.setText(R.string.login_title);
        btn_login.setAllCaps(true);
        btn_login.setTextSize(16);
        btn_login.setBackgroundColor(getResources().getColor(R.color.green));
        btn_login.setTextColor(getResources().getColor(R.color.white));

        loginButtonLayout.addView(btn_login);
    }

    private void setLoginLayout(){
        loginLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(70, 80, 70, 0);
        loginLayout.setLayoutParams(layoutParams);
        loginLayout.setGravity(Gravity.CENTER);

        TextView txt_alreadyHaveAccount = new TextView(this);
        txt_alreadyHaveAccount.setText(R.string.create_an_account);
        txt_alreadyHaveAccount.setTextSize(16);
        txt_alreadyHaveAccount.setTextColor(getResources().getColor(R.color.blue));

        txt_signUp = new TextView(this);
        txt_signUp.setText(R.string.signup);
        txt_signUp.setTextSize(16);
        txt_signUp.setTextColor(getResources().getColor(R.color.orange));
        txt_signUp.setTypeface(Typeface.DEFAULT_BOLD);

        loginLayout.addView(txt_alreadyHaveAccount);
        loginLayout.addView(txt_signUp);
    }
}