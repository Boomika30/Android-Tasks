package com.example.chatapp;

import static android.widget.LinearLayout.HORIZONTAL;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.InputType;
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

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.net.ssl.HttpsURLConnection;

public class ForgotPasswordActivity extends AppCompatActivity {
    LinearLayout parentLayout, usernameLayout, passwordLayout, confirmPasswordLayout, layoutButton, titleLayout;
    Button btn_updatePassword;
    EditText edt_username, edt_password, edt_confirmPassword;
    User user = new User();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_forgot_password);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        createTitleLayout();
        createEmailLayout();
        createPasswordLayout();
        createConfirmPasswordLayout();
        createButtonLayout();
        createParentLayout();
        setContentView(parentLayout);

        btn_updatePassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = edt_username.getText().toString();
                String password = edt_password.getText().toString();

                resetUserPassword(username, password, new User.UserCallback() {
                    @Override
                    public void onSuccess() {
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                startActivity(new Intent(ForgotPasswordActivity.this, MainActivity.class));
                                Toast.makeText(ForgotPasswordActivity.this, "Password updated successfully", Toast.LENGTH_SHORT).show();
                            }
                        });
                    }

                    @Override
                    public void onFailure(String errorMessage) {
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                Toast.makeText(ForgotPasswordActivity.this, "Failed to update the password", Toast.LENGTH_SHORT).show();
                            }
                        });
                    }
                });
            }
        });
    }

    public void resetUserPassword(String username, String password, User.UserCallback callback){
        user.getExecutorService().execute(new Runnable() {
            @Override
            public void run() {
                HttpURLConnection httpURLConnection = null;
                try {
                    URL url = new URL("http://34.205.202.244:8080/users/updatePassword");
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setDoInput(true);

                    JSONObject jsonObject = new JSONObject();
                    jsonObject.put("username", username);
                    jsonObject.put("password", password);

                    httpURLConnection.getOutputStream().write(jsonObject.toString().getBytes(StandardCharsets.UTF_8));

                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == HttpsURLConnection.HTTP_OK){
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

    private void createTitleLayout() {
        titleLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        titleLayout.setLayoutParams(layoutParams);
        layoutParams.setMargins(50, 40, 50, 20);
        titleLayout.setOrientation(LinearLayout.VERTICAL);
        titleLayout.setGravity(Gravity.CENTER);

        TextView txt_title = new TextView(this);
        txt_title.setText(R.string.reset_password);
        txt_title.setTextSize(20);
        txt_title.setTypeface(null, Typeface.BOLD);
        txt_title.setGravity(Gravity.CENTER);
        txt_title.setTextColor(getResources().getColor(R.color.violet));

        titleLayout.addView(txt_title);
    }

    private void createButtonLayout() {
        layoutButton = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutButton.setLayoutParams(layoutParams);
        layoutParams.setMargins(50, 40, 50, 20);
        layoutButton.setOrientation(HORIZONTAL);
        layoutButton.setGravity(Gravity.CENTER);

        btn_updatePassword = new Button(this);
        btn_updatePassword.setText(R.string.save);
        btn_updatePassword.setTextSize(16);
        btn_updatePassword.setTypeface(null, Typeface.BOLD);
        btn_updatePassword.setBackgroundResource(R.drawable.bg_border);
        btn_updatePassword.setTextColor(getResources().getColor(R.color.white));

        layoutButton.addView(btn_updatePassword);
    }

    private void createEmailLayout(){
        usernameLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        usernameLayout.setLayoutParams(layoutParams);
        layoutParams.setMargins(50, 40, 50, 20);
        usernameLayout.setOrientation(LinearLayout.VERTICAL);

        TextView txt_email = new TextView(this);
        txt_email.setText(R.string.username);
        txt_email.setTextSize(16);
        txt_email.setTypeface(Typeface.DEFAULT_BOLD);
        txt_email.setTextColor(getColor(R.color.light_blue));

        edt_username = new EditText(this);
        edt_username.setInputType(InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
        edt_username.setBackgroundResource(R.drawable.bg_file);
        edt_username.setTextColor(getColor(R.color.black));

        usernameLayout.addView(txt_email);
        usernameLayout.addView(edt_username);
    }

    private void createPasswordLayout(){
        passwordLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        passwordLayout.setLayoutParams(layoutParams);
        layoutParams.setMargins(50, 40, 50, 20);
        passwordLayout.setOrientation(LinearLayout.VERTICAL);

        TextView txt_password = new TextView(this);
        txt_password.setText(R.string.new_password);
        txt_password.setTextSize(16);
        txt_password.setTypeface(Typeface.DEFAULT_BOLD);
        txt_password.setTextColor(getColor(R.color.light_blue));

        edt_password = new EditText(this);
        edt_password.setInputType(InputType.TYPE_TEXT_VARIATION_PASSWORD);
        edt_password.setBackgroundResource(R.drawable.bg_file);
        edt_password.setTextColor(getColor(R.color.black));

        passwordLayout.addView(txt_password);
        passwordLayout.addView(edt_password);
    }

    private void createConfirmPasswordLayout(){
        confirmPasswordLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        confirmPasswordLayout.setLayoutParams(layoutParams);
        layoutParams.setMargins(50, 40, 50, 40);
        confirmPasswordLayout.setOrientation(LinearLayout.VERTICAL);

        TextView txt_confirmPassword = new TextView(this);
        txt_confirmPassword.setText(R.string.confirm_password);
        txt_confirmPassword.setTextSize(16);
        txt_confirmPassword.setTypeface(Typeface.DEFAULT_BOLD);
        txt_confirmPassword.setTextColor(getColor(R.color.light_blue));

        edt_confirmPassword = new EditText(this);
        edt_confirmPassword.setInputType(InputType.TYPE_TEXT_VARIATION_PASSWORD);
        edt_confirmPassword.setBackgroundResource(R.drawable.bg_file);
        edt_confirmPassword.setTextColor(getColor(R.color.black));

        confirmPasswordLayout.addView(txt_confirmPassword);
        confirmPasswordLayout.addView(edt_confirmPassword);
    }

    public void createParentLayout(){
        parentLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        parentLayout.setLayoutParams(layoutParams);
        parentLayout.setBackgroundColor(getColor(R.color.white));
        layoutParams.setMargins(40, 110, 40, 0);
        parentLayout.setOrientation(LinearLayout.VERTICAL);
        parentLayout.addView(titleLayout);
        parentLayout.addView(usernameLayout);
        parentLayout.addView(passwordLayout);
        parentLayout.addView(confirmPasswordLayout);
        parentLayout.addView(layoutButton);
    }
}