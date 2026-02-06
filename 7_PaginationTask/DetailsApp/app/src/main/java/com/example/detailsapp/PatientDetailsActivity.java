package com.example.detailsapp;

import static android.graphics.drawable.GradientDrawable.RECTANGLE;
import static android.widget.LinearLayout.HORIZONTAL;
import static android.widget.LinearLayout.VERTICAL;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class PatientDetailsActivity extends AppCompatActivity {
    CardView cardViewName, cardViewID, cardViewAge, cardViewGender, cardViewDate, cardViewReason, cardViewAttenderName, cardViewDoctorName, cardViewHospitalName, cardViewStatus;
    LinearLayout buttonLayout, parentLayout, scrollLayout;
    EditText edt_patientName, edt_age, edt_admittedDate, edt_admittedReason, edt_attenderName, edt_doctorName, edt_hospitalName, edt_patientStatus;
    Button btn_save;
    GradientDrawable drawable;
    LinearLayout.LayoutParams layoutParams;
    TextView edt_patientID;
    RadioGroup radioGroup;
    RadioButton btn_male, btn_female, btn_other;
    String gender, patientId, patientName, patientStatus, attenderName, admittedDate, admittedReason, doctorName, hospitalName;
    int patientAge;
    ExecutorService executor = Executors.newCachedThreadPool();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_patient_details);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        patientId = getIntent().getStringExtra("patientID");
        patientName = getIntent().getStringExtra("patientName");
        patientAge = getIntent().getIntExtra("patientAge", 0);
        gender = getIntent().getStringExtra("gender");
        admittedDate = getIntent().getStringExtra("admittedDate");
        admittedReason = getIntent().getStringExtra("admittedReason");
        attenderName = getIntent().getStringExtra("attenderName");
        doctorName = getIntent().getStringExtra("doctorName");
        hospitalName = getIntent().getStringExtra("hospitalName");
        patientStatus = getIntent().getStringExtra("patientStatus");

        drawable = new GradientDrawable();
        drawable.setShape(RECTANGLE);
        int stroke = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 2, this.getResources().getDisplayMetrics());
        int radius = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 8, this.getResources().getDisplayMetrics());
        drawable.setStroke(stroke, ContextCompat.getColor(this, R.color.lgreen));
        drawable.setCornerRadius(radius);

        layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(30, 0, 30, 0);

        setScrollLayout();
        setPatientIDLayout();
        setNameLayout();
        setPatientAgeLayout();
        setPatientGenderLayout();
        setAdmittedDateLayout();
        setAdmittedReasonLayout();
        setAttenderNameLayout();
        setDoctorNameLayout();
        setHospitalNameLayout();
        setPatientStatusLayout();
        setButtonLayout();
        setParentLayout();
        setContentView(parentLayout);

        btn_save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                PatientDetails updatedPatientDetail = new PatientDetails(edt_patientID.getText().toString(), edt_patientName.getText().toString(), Integer.parseInt(edt_age.getText().toString()), gender, edt_admittedDate.getText().toString(),
                        edt_admittedReason.getText().toString(), edt_attenderName.getText().toString(), edt_doctorName.getText().toString(), edt_hospitalName.getText().toString(), edt_patientStatus.getText().toString());

                updatePatientDetails(updatedPatientDetail, new PatientDetails.Callback() {
                    @Override
                    public void onSuccess(String response) {
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                Toast.makeText(PatientDetailsActivity.this, response, Toast.LENGTH_SHORT).show();
                                startActivity(new Intent(PatientDetailsActivity.this, MainActivity.class));
                            }
                        });
                    }

                    @Override
                    public void onFailure(String response) {
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                Toast.makeText(PatientDetailsActivity.this, response, Toast.LENGTH_SHORT).show();
                            }
                        });
                    }
                });
            }
        });
    }

    public void updatePatientDetails(PatientDetails patientDetails, PatientDetails.Callback callback){
        executor.execute(new Runnable() {
            @Override
            public void run() {
                HttpURLConnection httpURLConnection = null;
                try {
                    URL url = new URL("http://137.97.183.210:8081/updatePatientDetails");
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setRequestMethod("PUT");
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    httpURLConnection.setRequestProperty("Accept", "application/json");
                    httpURLConnection.setDoOutput(true);

                    JSONObject jsonObject = new JSONObject();
                    jsonObject.put("patientID", patientDetails.getPatientID());
                    jsonObject.put("patientName", patientDetails.getPatientName());
                    jsonObject.put("patientAge", patientDetails.getPatientAge());
                    jsonObject.put("gender", patientDetails.getGender());
                    jsonObject.put("admittedDate", patientDetails.getAdmittedDate());
                    jsonObject.put("admittedReason", patientDetails.getAdmittedReason());
                    jsonObject.put("attenderName", patientDetails.getAttenderName());
                    jsonObject.put("doctorName", patientDetails.getDoctorName());
                    jsonObject.put("hospitalName", patientDetails.getHospitalName());
                    jsonObject.put("patientStatus", patientDetails.getPatientStatus());

                    httpURLConnection.getOutputStream().write(jsonObject.toString().getBytes(StandardCharsets.UTF_8));

                    int responseCode = httpURLConnection.getResponseCode();
                    InputStream inputStream;
                    if (responseCode == HttpURLConnection.HTTP_OK){
                        inputStream = httpURLConnection.getInputStream();
                    }else {
                        inputStream = httpURLConnection.getErrorStream();
                    }

                    BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
                    StringBuilder builder = new StringBuilder();
                    String line ;
                    while ((line = reader.readLine()) != null){
                        builder.append(line);
                    }

                    String response = builder.toString();
                    callback.onSuccess(response);
                }catch (Exception e){
                    callback.onFailure(e.getMessage());
                }
            }
        });
    }

    public void setNameLayout(){
        cardViewName = new CardView(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(40, 50, 40, 20);
        cardViewName.setLayoutParams(layoutParams);
        cardViewName.setElevation(8);
        cardViewName.setRadius(10);

        LinearLayout nameLayout = new LinearLayout(this);
        nameLayout.setPadding(40, 50, 40,50);
        nameLayout.setOrientation(VERTICAL);
        nameLayout.setLayoutParams(layoutParams);

        TextView textView = new TextView(this);
        textView.setTextSize(15);
        textView.setText("Patient Name");
        textView.setAllCaps(true);
        textView.setTextColor(getColor(R.color.green));

        edt_patientName = new EditText(this);
        edt_patientName.setText(patientName);
        edt_patientName.setBackgroundTintList(ColorStateList.valueOf(getColor(R.color.llgreen)));

        nameLayout.addView(textView);
        nameLayout.addView(edt_patientName);

        cardViewName.addView(nameLayout);
    }

    public void setPatientIDLayout(){
        cardViewID = new CardView(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(40, 50, 40, 20);
        cardViewID.setLayoutParams(layoutParams);
        cardViewID.setElevation(8);
        cardViewID.setRadius(10);

        LinearLayout patientIDLayout = new LinearLayout(this);
        patientIDLayout.setPadding(40, 50, 40,50);
        patientIDLayout.setOrientation(VERTICAL);
        patientIDLayout.setLayoutParams(layoutParams);

        TextView textView = new TextView(this);
        textView.setTextSize(15);
        textView.setText("Patient ID");
        textView.setAllCaps(true);
        textView.setTextColor(getColor(R.color.green));

        edt_patientID = new TextView(this);
        edt_patientID.setText(patientId);
        edt_patientID.setTextSize(18);
        edt_patientID.setPadding(0, 15, 0, 5);

        patientIDLayout.addView(textView);
        patientIDLayout.addView(edt_patientID);

        cardViewID.addView(patientIDLayout);
    }

    public void setPatientAgeLayout(){
        cardViewAge = new CardView(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(40, 50, 40, 20);
        cardViewAge.setLayoutParams(layoutParams);
        cardViewAge.setElevation(8);
        cardViewAge.setRadius(10);

        LinearLayout patientAgeLayout = new LinearLayout(this);
        patientAgeLayout.setPadding(40, 50, 40,50);
        patientAgeLayout.setOrientation(VERTICAL);
        patientAgeLayout.setLayoutParams(layoutParams);

        TextView textView = new TextView(this);
        textView.setTextSize(15);
        textView.setText("Patient Age");
        textView.setAllCaps(true);
        textView.setTextColor(getColor(R.color.green));

        edt_age = new EditText(this);
        edt_age.setText(String.valueOf(patientAge));
        edt_age.setBackgroundTintList(ColorStateList.valueOf(getColor(R.color.llgreen)));

        patientAgeLayout.addView(textView);
        patientAgeLayout.addView(edt_age);

        cardViewAge.addView(patientAgeLayout);
    }

    public void setPatientGenderLayout(){
        cardViewGender = new CardView(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(40, 50, 40, 20);
        cardViewGender.setLayoutParams(layoutParams);
        cardViewGender.setElevation(8);
        cardViewGender.setRadius(10);

        LinearLayout patientGenderLayout = new LinearLayout(this);
        patientGenderLayout.setPadding(40, 50, 40,50);
        patientGenderLayout.setOrientation(VERTICAL);
        patientGenderLayout.setLayoutParams(layoutParams);

        TextView textView = new TextView(this);
        textView.setTextSize(15);
        textView.setText("Gender");
        textView.setAllCaps(true);
        textView.setTextColor(getColor(R.color.green));

        radioGroup = new RadioGroup(this);
        radioGroup.setPadding(0, 30, 0,30);
        radioGroup.setOrientation(HORIZONTAL);

        ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{-android.R.attr.state_enabled}, new int[]{android.R.attr.state_enabled}},
                new int[]{Color.BLACK, getColor(R.color.llgreen)});

        btn_female = new RadioButton(this);
        btn_female.setText("Female");
        btn_female.setButtonTintList(colorStateList);
        btn_female.setId(View.generateViewId());

        btn_male = new RadioButton(this);
        btn_male.setText("Male");
        btn_male.setButtonTintList(colorStateList);
        btn_male.setId(View.generateViewId());

        btn_other = new RadioButton(this);
        btn_other.setText("Others");
        btn_other.setButtonTintList(colorStateList);
        btn_other.setId(View.generateViewId());

        radioGroup.addView(btn_female);
        radioGroup.addView(btn_male);
        radioGroup.addView(btn_other);

        if (gender != null) {
            switch (gender) {
                case "Female":
                    btn_female.setChecked(true);
                    break;

                case "female":
                    btn_female.setChecked(true);
                    break;

                case "Male":
                    btn_male.setChecked(true);
                    break;

                case "male":
                    btn_male.setChecked(true);
                    break;

                case "Others":
                    btn_other.setChecked(true);
                    break;

                case "Other":
                    btn_other.setChecked(true);
                    break;
            }
        }

        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull RadioGroup radioGroup, int i) {
                RadioButton selected = findViewById(i);
                gender = selected.getText().toString();
            }
        });

        patientGenderLayout.addView(textView);
        patientGenderLayout.addView(radioGroup);

        cardViewGender.addView(patientGenderLayout);
    }

    public void setAdmittedDateLayout(){
        cardViewDate = new CardView(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(40, 50, 40, 20);
        cardViewDate.setLayoutParams(layoutParams);
        cardViewDate.setElevation(8);
        cardViewDate.setRadius(10);

        LinearLayout admittedDateLayout = new LinearLayout(this);
        admittedDateLayout.setPadding(40, 50, 40,50);
        admittedDateLayout.setOrientation(VERTICAL);
        admittedDateLayout.setLayoutParams(layoutParams);

        TextView textView = new TextView(this);
        textView.setTextSize(15);
        textView.setText("Admitted date");
        textView.setAllCaps(true);
        textView.setTextColor(getColor(R.color.green));

        edt_admittedDate = new EditText(this);
        edt_admittedDate.setText(admittedDate);
        edt_admittedDate.setBackgroundTintList(ColorStateList.valueOf(getColor(R.color.llgreen)));

        admittedDateLayout.addView(textView);
        admittedDateLayout.addView(edt_admittedDate);

        cardViewDate.addView(admittedDateLayout);
    }

    public void setAdmittedReasonLayout(){
        cardViewReason = new CardView(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(40, 50, 40, 20);
        cardViewReason.setLayoutParams(layoutParams);
        cardViewReason.setElevation(8);
        cardViewReason.setRadius(10);

        LinearLayout admittedReasonLayout = new LinearLayout(this);
        admittedReasonLayout.setPadding(40, 50, 40,50);
        admittedReasonLayout.setOrientation(VERTICAL);
        admittedReasonLayout.setLayoutParams(layoutParams);

        TextView textView = new TextView(this);
        textView.setTextSize(15);
        textView.setText("Admitted reason");
        textView.setAllCaps(true);
        textView.setTextColor(getColor(R.color.green));

        edt_admittedReason = new EditText(this);
        edt_admittedReason.setText(admittedReason);
        edt_admittedReason.setBackgroundTintList(ColorStateList.valueOf(getColor(R.color.llgreen)));

        admittedReasonLayout.addView(textView);
        admittedReasonLayout.addView(edt_admittedReason);

        cardViewReason.addView(admittedReasonLayout);
    }

    public void setAttenderNameLayout(){
        cardViewAttenderName = new CardView(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(40, 50, 40, 20);
        cardViewAttenderName.setLayoutParams(layoutParams);
        cardViewAttenderName.setElevation(8);
        cardViewAttenderName.setRadius(10);

        LinearLayout attenderNameLayout = new LinearLayout(this);
        attenderNameLayout.setPadding(40, 50, 40,50);
        attenderNameLayout.setOrientation(VERTICAL);
        attenderNameLayout.setLayoutParams(layoutParams);

        TextView textView = new TextView(this);
        textView.setTextSize(15);
        textView.setText("attender name");
        textView.setAllCaps(true);
        textView.setTextColor(getColor(R.color.green));

        edt_attenderName = new EditText(this);
        edt_attenderName.setText(attenderName);
        edt_attenderName.setBackgroundTintList(ColorStateList.valueOf(getColor(R.color.llgreen)));

        attenderNameLayout.addView(textView);
        attenderNameLayout.addView(edt_attenderName);

        cardViewAttenderName.addView(attenderNameLayout);
    }

    public void setDoctorNameLayout(){
        cardViewDoctorName = new CardView(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(40, 50, 40, 20);
        cardViewDoctorName.setLayoutParams(layoutParams);
        cardViewDoctorName.setElevation(8);
        cardViewDoctorName.setRadius(10);

        LinearLayout doctorNameLayout = new LinearLayout(this);
        doctorNameLayout.setPadding(40, 50, 40,50);
        doctorNameLayout.setOrientation(VERTICAL);
        doctorNameLayout.setLayoutParams(layoutParams);

        TextView textView = new TextView(this);
        textView.setTextSize(15);
        textView.setText("doctor name");
        textView.setAllCaps(true);
        textView.setTextColor(getColor(R.color.green));

        edt_doctorName = new EditText(this);
        edt_doctorName.setText(doctorName);
        edt_doctorName.setBackgroundTintList(ColorStateList.valueOf(getColor(R.color.llgreen)));

        doctorNameLayout.addView(textView);
        doctorNameLayout.addView(edt_doctorName);

        cardViewDoctorName.addView(doctorNameLayout);
    }

    public void setHospitalNameLayout(){
        cardViewHospitalName = new CardView(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(40, 50, 40, 20);
        cardViewHospitalName.setLayoutParams(layoutParams);
        cardViewHospitalName.setElevation(8);
        cardViewHospitalName.setRadius(10);

        LinearLayout hospitalNameLayout = new LinearLayout(this);
        hospitalNameLayout.setPadding(40, 50, 40,50);
        hospitalNameLayout.setOrientation(VERTICAL);
        hospitalNameLayout.setLayoutParams(layoutParams);

        TextView textView = new TextView(this);
        textView.setTextSize(15);
        textView.setText("Hospital name");
        textView.setAllCaps(true);
        textView.setTextColor(getColor(R.color.green));

        edt_hospitalName = new EditText(this);
        edt_hospitalName.setText(hospitalName);
        edt_hospitalName.setBackgroundTintList(ColorStateList.valueOf(getColor(R.color.llgreen)));

        hospitalNameLayout.addView(textView);
        hospitalNameLayout.addView(edt_hospitalName);

        cardViewHospitalName.addView(hospitalNameLayout);
    }

    public void setPatientStatusLayout(){
        cardViewStatus = new CardView(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(40, 50, 40, 20);
        cardViewStatus.setLayoutParams(layoutParams);
        cardViewStatus.setElevation(8);
        cardViewStatus.setRadius(10);

        LinearLayout patientStatusLayout = new LinearLayout(this);
        patientStatusLayout.setPadding(40, 50, 40,50);
        patientStatusLayout.setOrientation(VERTICAL);
        patientStatusLayout.setLayoutParams(layoutParams);

        TextView textView = new TextView(this);
        textView.setTextSize(15);
        textView.setText("Patient status");
        textView.setAllCaps(true);
        textView.setTextColor(getColor(R.color.green));

        edt_patientStatus = new EditText(this);
        edt_patientStatus.setText(patientStatus);
        edt_patientStatus.setBackgroundTintList(ColorStateList.valueOf(getColor(R.color.llgreen)));

        patientStatusLayout.addView(textView);
        patientStatusLayout.addView(edt_patientStatus);

        cardViewStatus.addView(patientStatusLayout);
    }

    public void setButtonLayout() {
        buttonLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(0, 50, 0, 170);
        buttonLayout.setLayoutParams(layoutParams);
        buttonLayout.setOrientation(VERTICAL);
        buttonLayout.setGravity(Gravity.CENTER);

        GradientDrawable data_drawable = new GradientDrawable();
        data_drawable.setShape(RECTANGLE);
        int data_radius = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 8, this.getResources().getDisplayMetrics());
        data_drawable.setColor(ContextCompat.getColor(this, R.color.green));
        data_drawable.setCornerRadius(data_radius);

        btn_save = new Button(this);
        LinearLayout.LayoutParams layoutParams1 = new LinearLayout.LayoutParams(600, ViewGroup.LayoutParams.WRAP_CONTENT);
        btn_save.setLayoutParams(layoutParams1);
        btn_save.setText("save");
        btn_save.setAllCaps(true);
        btn_save.setTypeface(Typeface.DEFAULT_BOLD);
        btn_save.setBackgroundColor(getColor(R.color.green));
        btn_save.setBackground(data_drawable);
        btn_save.setTextColor(getColor(R.color.white));

        buttonLayout.addView(btn_save);
    }

    private void setScrollLayout(){
        scrollLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        layoutParams.setMargins(20, 30, 20, 0);
        scrollLayout.setLayoutParams(layoutParams);
        scrollLayout.setOrientation(VERTICAL);
    }

    public void setParentLayout(){
        parentLayout = new LinearLayout(this);
        parentLayout.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        parentLayout.setOrientation(VERTICAL);
        parentLayout.setBackgroundResource(R.drawable.img);

        TextView textView = new TextView(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(0, 120, 0, 0);
        textView.setLayoutParams(layoutParams);
        textView.setText("Patient Details");
        textView.setTextColor(getColor(R.color.green));
        textView.setAllCaps(true);
        textView.setTextSize(20);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setGravity(Gravity.CENTER);

        scrollLayout.addView(textView);
        scrollLayout.addView(cardViewID);
        scrollLayout.addView(cardViewName);
        scrollLayout.addView(cardViewAge);
        scrollLayout.addView(cardViewGender);
        scrollLayout.addView(cardViewDate);
        scrollLayout.addView(cardViewReason);
        scrollLayout.addView(cardViewAttenderName);
        scrollLayout.addView(cardViewDoctorName);
        scrollLayout.addView(cardViewHospitalName);
        scrollLayout.addView(cardViewStatus);
        scrollLayout.addView(buttonLayout);

        ScrollView scrollView = new ScrollView(this);
        LinearLayout.LayoutParams layoutParams1 = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        layoutParams1.setMargins(0, 0, 0, 0);
        scrollView.setLayoutParams(layoutParams1);

        scrollView.addView(scrollLayout);
        parentLayout.addView(scrollView);
    }
}