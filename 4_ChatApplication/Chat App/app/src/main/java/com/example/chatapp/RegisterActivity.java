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

import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;

public class RegisterActivity extends AppCompatActivity {
    LinearLayout parentLayout, usernameLayout, passwordLayout, confirmPasswordLayout,
            phoneLayout, layoutButton, loginLinkLayout, imageLayout;
    Button btn_signup;
    TextView txt_loginLink;
    EditText edt_username, edt_password, edt_confirmPassword, edt_phone;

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
        createImageLayout();
        createUsernameLayout();
        createPhoneLayout();
        createPasswordLayout();
        createConfirmPasswordLayout();
        createSignUpButton();
        createLoginLinkLayout();
        createParentLayout();
        setContentView(parentLayout);

        btn_signup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = edt_username.getText().toString();
                String password = edt_password.getText().toString();
                String confirmPassword = edt_confirmPassword.getText().toString();
                Long phone = Long.parseLong(edt_phone.getText().toString());

                if (username.isEmpty() || password.isEmpty() || phone == null){
                    Toast.makeText(RegisterActivity.this, "Fields are empty. Please enter the required details", Toast.LENGTH_SHORT).show();
                } else if (!Pattern.matches("^[A-Z][a-z]* [A-Z][a-z]*$", username)) {
                    Toast.makeText(RegisterActivity.this, "Enter your first and last name and should not use digits", Toast.LENGTH_SHORT).show();
                } else if (!Pattern.matches("^[6789]\\d{9}$", edt_phone.getText().toString())) { // \d means [0-9]
                    Toast.makeText(RegisterActivity.this, "Phone number should be 10 digits long and start with 6-9.", Toast.LENGTH_SHORT).show();
                } else if (!password.matches(confirmPassword)) {
                    Toast.makeText(RegisterActivity.this, "Password and Confirm Password is not matching", Toast.LENGTH_SHORT).show();
                } else {
                    User user = new User(username, phone, password, confirmPassword);
                    signupUser(user, new User.UserCallback() {
                        @Override
                        public void onSuccess() {
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    Toast.makeText(RegisterActivity.this, "Signup Successful", Toast.LENGTH_SHORT).show();
                                    Intent intent = new Intent(RegisterActivity.this, MainActivity.class);
                                    startActivity(intent);
                                }
                            });
                        }

                        @Override
                        public void onFailure(String errorMessage) {
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    Toast.makeText(RegisterActivity.this, "User already exists" + errorMessage, Toast.LENGTH_SHORT).show();
                                }
                            });
                        }
                    });
                }
            }
        });

        txt_loginLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(RegisterActivity.this, MainActivity.class));
            }
        });
    }

    public void signupUser(User user, User.UserCallback callback){
        user.getExecutorService().execute(new Runnable() {
            @Override
            public void run() {
                HttpURLConnection httpURLConnection = null;
                try {
                    URL url = new URL("http://34.205.202.244:8080/users/register");
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    httpURLConnection.setRequestProperty("Accept", "application/json");
                    httpURLConnection.setDoOutput(true);

                    JSONObject jsonObject = new JSONObject();
                    jsonObject.put("username", user.getUsername());
                    jsonObject.put("phoneNumber", user.getUserPhone());
                    jsonObject.put("password", user.getPassword());

                    httpURLConnection.getOutputStream().write(jsonObject.toString().getBytes(StandardCharsets.UTF_8));

                    int responseCode = httpURLConnection.getResponseCode();

                    if (responseCode == HttpURLConnection.HTTP_CREATED){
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

    private void createImageLayout() {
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
        txt_title.setText(R.string.signup_title);
        txt_title.setTextSize(18);
        txt_title.setGravity(Gravity.CENTER);
        txt_title.setTypeface(null, Typeface.BOLD);
        txt_title.setTextColor(getResources().getColor(R.color.violet));

        imageLayout.addView(imageView);
        imageLayout.addView(txt_title);
    }

    private void createUsernameLayout() {
        usernameLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        usernameLayout.setLayoutParams(layoutParams);
        layoutParams.setMargins(50, 20, 50, 20);
        usernameLayout.setOrientation(LinearLayout.VERTICAL);

        TextView txt_username = new TextView(this);
        txt_username.setText(R.string.username);
        txt_username.setTypeface(Typeface.DEFAULT_BOLD);
        txt_username.setTextColor(getColor(R.color.light_blue));
        txt_username.setTextSize(16);

        edt_username = new EditText(this);
        edt_username.setInputType(InputType.TYPE_CLASS_TEXT);
        edt_username.setBackgroundResource(R.drawable.bg_file);
        edt_username.setTextColor(getColor(R.color.black));

        usernameLayout.addView(txt_username);
        usernameLayout.addView(edt_username);
    }

    private void createPasswordLayout(){
        passwordLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        passwordLayout.setLayoutParams(layoutParams);
        layoutParams.setMargins(50, 40, 50, 20);
        passwordLayout.setOrientation(LinearLayout.VERTICAL);

        TextView txt_password = new TextView(this);
        txt_password.setText(R.string.password);
        txt_password.setTypeface(Typeface.DEFAULT_BOLD);
        txt_password.setTextColor(getColor(R.color.light_blue));
        txt_password.setTextSize(16);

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
        layoutParams.setMargins(50, 40, 50, 20);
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

    private void createPhoneLayout(){
        phoneLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        phoneLayout.setLayoutParams(layoutParams);
        layoutParams.setMargins(50, 40, 50, 60);
        phoneLayout.setOrientation(LinearLayout.VERTICAL);

        TextView txt_phone = new TextView(this);
        txt_phone.setText(R.string.phone);
        txt_phone.setTextSize(16);
        txt_phone.setTypeface(Typeface.DEFAULT_BOLD);
        txt_phone.setTextColor(getColor(R.color.light_blue));

        edt_phone = new EditText(this);
        edt_phone.setInputType(InputType.TYPE_CLASS_PHONE);
        edt_phone.setBackgroundResource(R.drawable.bg_file);
        edt_phone.setTextColor(getColor(R.color.black));

        phoneLayout.addView(txt_phone);
        phoneLayout.addView(edt_phone);
    }

    public void createSignUpButton(){
        layoutButton = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(0, 50, 0, 0);
        layoutButton.setLayoutParams(layoutParams);
        layoutButton.setOrientation(HORIZONTAL);
        layoutButton.setGravity(Gravity.CENTER);

        btn_signup = new Button(this);
        btn_signup.setText(R.string.signup);
        btn_signup.setTextSize(16);
        btn_signup.setTypeface(null, Typeface.BOLD);
        btn_signup.setBackgroundResource(R.drawable.bg_border);
        btn_signup.setTextColor(getResources().getColor(R.color.white));

        layoutButton.addView(btn_signup);
    }

    private void createLoginLinkLayout(){
        loginLinkLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        loginLinkLayout.setLayoutParams(layoutParams);
        layoutParams.setMargins(30, 30, 30, 20);
        loginLinkLayout.setOrientation(HORIZONTAL);
        loginLinkLayout.setGravity(Gravity.CENTER);

        TextView txt_login = new TextView(this);
        txt_login.setText(R.string.already_have_an_account);
        txt_login.setTextSize(17);
        txt_login.setTextColor(getResources().getColor(R.color.violet));

        txt_loginLink = new TextView(this);
        txt_loginLink.setText(R.string.login);
        txt_loginLink.setTextColor(getResources().getColor(R.color.light_blue));
        txt_loginLink.setTextSize(17);
        txt_loginLink.setTypeface(null, Typeface.BOLD);

        loginLinkLayout.addView(txt_login);
        loginLinkLayout.addView(txt_loginLink);
    }

    public void createParentLayout(){
        parentLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        parentLayout.setLayoutParams(layoutParams);
        parentLayout.setBackgroundColor(getColor(R.color.white));
        layoutParams.setMargins(40, 110, 40, 0);
        parentLayout.setOrientation(LinearLayout.VERTICAL);
        parentLayout.addView(imageLayout);
        parentLayout.addView(usernameLayout);
        parentLayout.addView(phoneLayout);
        parentLayout.addView(passwordLayout);
        parentLayout.addView(confirmPasswordLayout);
        parentLayout.addView(layoutButton);
        parentLayout.addView(loginLinkLayout);
    }
}