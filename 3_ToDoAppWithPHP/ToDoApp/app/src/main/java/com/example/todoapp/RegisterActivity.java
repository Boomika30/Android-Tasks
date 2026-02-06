package com.example.todoapp;

import static android.widget.LinearLayout.VERTICAL;
import android.content.Intent;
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
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class RegisterActivity extends AppCompatActivity {
    LinearLayout parentLayout, usernameLayout, emailLayout, passwordLayout, confirmPasswordLayout, registerLayout, buttonLayout, titleLayout;
    EditText edt_username, edt_email, edt_password, edt_confirmPassword;
    Button btn_signUp;
    TextView txt_login;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        setTileLayout();
        setUsernameLayout();
        setEmailLayout();
        setPasswordLayout();
        setConfirmPasswordLayout();
        setButtonLayout();
        setRegisterLayout();
        setParentLayout();
        setContentView(parentLayout);

        txt_login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
            }
        });


        btn_signUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = edt_username.getText().toString();
                String email = edt_email.getText().toString();
                String password = edt_password.getText().toString();
                String confirmPassword = edt_confirmPassword.getText().toString();
                User user = new User(username, email, password, confirmPassword);

                if (username.isEmpty()) {
                    edt_username.setError("Enter username");
                } else if (email.isEmpty()) {
                    edt_email.setError("Enter email");
                } else if (password.isEmpty()) {
                    edt_password.setError("Enter password");
                } else if (confirmPassword.isEmpty()) {
                    edt_confirmPassword.setError("Enter confirmPassword");
                } else {
                    signupUser(user, new User.UserCallback() {
                        @Override
                        public void onSuccess() {
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    Toast.makeText(RegisterActivity.this, "SignUp Successful", Toast.LENGTH_SHORT).show();
                                    startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
                                }
                            });
                        }

                        @Override
                        public void onFailure(String errorMessage) {
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    Toast.makeText(RegisterActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
                                }
                            });
                        }
                    });
                }
            }
        });
    }

    public void signupUser(User user, User.UserCallback callback){
        user.getExecutor().execute(new Runnable() {
            @Override
            public void run() {
                HttpURLConnection httpURLConnection = null;
                try {
                    URL url = new URL("http://todo.tmsrct.com:81/api/v1/index");
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    httpURLConnection.setRequestProperty("Accept", "application/json");
                    httpURLConnection.setDoOutput(true);

                    JSONObject jsonObject = new JSONObject();
                    jsonObject.put("username", user.getUsername());
                    jsonObject.put("email", user.getEmail());
                    jsonObject.put("password", user.getPassword());
                    jsonObject.put("confirmPassword", user.getConfirmPassword());

                    httpURLConnection.getOutputStream().write(jsonObject.toString().getBytes(StandardCharsets.UTF_8));
                    String responseMessage = httpURLConnection.getResponseMessage();

                    if (responseMessage.equals("Created")){
                        callback.onSuccess();
                    } else {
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

    private void setParentLayout(){
        parentLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        parentLayout.setLayoutParams(layoutParams);
        layoutParams.setMargins(20, 100, 20, 0);
        parentLayout.setOrientation(VERTICAL);

        parentLayout.addView(titleLayout);
        parentLayout.addView(usernameLayout);
        parentLayout.addView(emailLayout);
        parentLayout.addView(passwordLayout);
        parentLayout.addView(confirmPasswordLayout);
        parentLayout.addView(buttonLayout);
        parentLayout.addView(registerLayout);
    }

    private void setTileLayout(){
        titleLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(0, 80, 0, 0);
        titleLayout.setLayoutParams(layoutParams);
        titleLayout.setGravity(VERTICAL);
        titleLayout.setGravity(Gravity.CENTER);

        TextView txt_title = new TextView(this);
        txt_title.setText(R.string.signup_title);
        txt_title.setTextSize(25);
        txt_title.setTextColor(getResources().getColor(R.color.violet));
        txt_title.setTypeface(Typeface.DEFAULT_BOLD);

        titleLayout.addView(txt_title);
    }

    private void setUsernameLayout() {
        usernameLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        usernameLayout.setLayoutParams(layoutParams);
        layoutParams.setMargins(70, 100, 70, 0);
        usernameLayout.setOrientation(VERTICAL);

        TextView txt_username = new TextView(this);
        txt_username.setText(R.string.username);
        txt_username.setTextSize(16);
        txt_username.setTypeface(Typeface.DEFAULT_BOLD);

        edt_username = new EditText(this);
        edt_username.setBackgroundResource(R.drawable.bg_file);
        edt_username.setPadding(20,20,20,20);

        usernameLayout.addView(txt_username);
        usernameLayout.addView(edt_username);
    }

    private void setEmailLayout() {
        emailLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        emailLayout.setLayoutParams(layoutParams);
        layoutParams.setMargins(70, 80, 70, 0);
        emailLayout.setOrientation(VERTICAL);

        TextView txt_email = new TextView(this);
        txt_email.setText(R.string.email);
        txt_email.setTextSize(16);
        txt_email.setTypeface(Typeface.DEFAULT_BOLD);

        edt_email = new EditText(this);
        edt_email.setBackgroundResource(R.drawable.bg_file);
        edt_email.setPadding(20,20,20,20);

        emailLayout.addView(txt_email);
        emailLayout.addView(edt_email);
    }

    private void setPasswordLayout() {
        passwordLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        passwordLayout.setLayoutParams(layoutParams);
        layoutParams.setMargins(70, 80, 70, 0);
        passwordLayout.setOrientation(VERTICAL);

        TextView txt_password = new TextView(this);
        txt_password.setText(R.string.password);
        txt_password.setTextSize(16);
        txt_password.setTypeface(Typeface.DEFAULT_BOLD);

        edt_password = new EditText(this);
        edt_password.setBackgroundResource(R.drawable.bg_file);
        edt_password.setPadding(20,20,20,20);

        passwordLayout.addView(txt_password);
        passwordLayout.addView(edt_password);
    }

    private void setConfirmPasswordLayout() {
        confirmPasswordLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        confirmPasswordLayout.setLayoutParams(layoutParams);
        layoutParams.setMargins(70, 80, 70, 0);
        confirmPasswordLayout.setOrientation(VERTICAL);

        TextView txt_confirmPassword = new TextView(this);
        txt_confirmPassword.setText(R.string.confirm_password);
        txt_confirmPassword.setTextSize(16);
        txt_confirmPassword.setTypeface(Typeface.DEFAULT_BOLD);

        edt_confirmPassword = new EditText(this);
        edt_confirmPassword.setBackgroundResource(R.drawable.bg_file);
        edt_confirmPassword.setPadding(20,20,20,20);

        confirmPasswordLayout.addView(txt_confirmPassword);
        confirmPasswordLayout.addView(edt_confirmPassword);
    }

    private void setButtonLayout() {
        buttonLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(0, 80, 0, 0);
        buttonLayout.setLayoutParams(layoutParams);
        buttonLayout.setGravity(VERTICAL);
        buttonLayout.setGravity(Gravity.CENTER);

        btn_signUp = new Button(this);
        btn_signUp.setText(R.string.signup);
        btn_signUp.setAllCaps(true);
        btn_signUp.setTextSize(16);
        btn_signUp.setBackgroundColor(getResources().getColor(R.color.green));
        btn_signUp.setTextColor(getResources().getColor(R.color.white));

        buttonLayout.addView(btn_signUp);
    }

    private void setRegisterLayout(){
        registerLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(70, 80, 70, 0);
        registerLayout.setLayoutParams(layoutParams);
        registerLayout.setGravity(Gravity.CENTER);

        TextView txt_createAccount = new TextView(this);
        txt_createAccount.setText(R.string.already_have_an_account);
        txt_createAccount.setTextSize(16);
        txt_createAccount.setTextColor(getResources().getColor(R.color.blue));

        txt_login = new TextView(this);
        txt_login.setText(R.string.login);
        txt_login.setTextSize(16);
        txt_login.setTextColor(getResources().getColor(R.color.orange));
        txt_login.setTypeface(Typeface.DEFAULT_BOLD);

        registerLayout.addView(txt_createAccount);
        registerLayout.addView(txt_login);
    }
}