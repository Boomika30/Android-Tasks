package com.example.registerapp;

import static android.widget.LinearLayout.HORIZONTAL;
import static android.widget.LinearLayout.VERTICAL;
import android.Manifest;
import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.provider.Settings;
import android.text.InputType;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.Priority;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.face.FaceDetection;
import com.google.mlkit.vision.face.FaceDetector;
import com.google.mlkit.vision.face.FaceDetectorOptions;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class MainActivity extends AppCompatActivity implements SensorEventListener {
    LinearLayout scrollLayout, parentLayout, imageLayout, nameLayout,nameLayout1, emailLayout, collegeLayout,
            phoneLayout, courseLayout, dobLayout, genderLayout, addressLayout, buttonLayout;
    Button btn_register;
    EditText edt_firstName, edt_lastName, edt_email, edt_college, edt_phone, edt_course, edt_dob, edt_address;
    ImageView imageView, calender;
    CardView cardViewName, cardViewName1, cardViewEmail,
            cardViewCollege, cardViewPhone, cardViewCourse, cardViewDob, cardViewGender, cardViewAddress;
    RadioGroup radioGroup;
    RadioButton btn_male, btn_female, btn_other;
    SensorManager sensorManager;
    Sensor lightSensor, proximitySensor, accelerometerSensor, temperatureSensor;
    String gender, image;
    float latitude, longitude, light, proximity, temp, accel;
    float[] accelValues = new float[3];
    Bitmap bitmap;
    FusedLocationProviderClient fusedLocationProviderClient;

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
        scrollLayout();
        setImageLayout();
        setNameLayout();
        setNameLayout1();
        setEmailLayout();
        setPhoneLayout();
        setCollegeLayout();
        setCourseName();
        setGenderLayout();
        setDOBLayout();
        setGenderLayout();
        setAddress();
        setButtonLayout();
        setParentLayout();
        setContentView(parentLayout);

        // dialog to display the image options such as camera and gallery
        Dialog dialog = new Dialog(MainActivity.this);
        // dialog to display the calendar
        Dialog calenderDialog = new Dialog(MainActivity.this);
        // creating the instance of the sensor manager.
        sensorManager = (SensorManager) getSystemService(SENSOR_SERVICE);
        // creating the instance of the sensors
        //measures the ambient(surroundings) light level to take a photo
        lightSensor = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT);

        // measures the distance from the phone to the nearest object
        proximitySensor = sensorManager.getDefaultSensor(Sensor.TYPE_PROXIMITY);

        // detects the acceleration forces in xyz axes. To check if the device is shaking.
        accelerometerSensor = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        // to get the the temperature of the surroundings
        temperatureSensor = sensorManager.getDefaultSensor(Sensor.TYPE_AMBIENT_TEMPERATURE);
        // to get the location
        fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(this);

        // validates if the sensor is available in the device
        if (lightSensor == null) {
            Toast.makeText(this, "Light Sensor is not Available", Toast.LENGTH_SHORT).show();
        }

        if (proximitySensor == null){
            Toast.makeText(this, "Proximity Sensor is not Available", Toast.LENGTH_SHORT).show();
        }

        if (accelerometerSensor == null){
            Toast.makeText(this, "Accelerometer Sensor is not Available", Toast.LENGTH_SHORT).show();
        }

        if (temperatureSensor == null){
            Toast.makeText(this, "Temperature Sensor is not Available", Toast.LENGTH_SHORT).show();
        }

        // to get the gender data
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                RadioButton selectedButton = findViewById(checkedId);
                gender = selectedButton.getText().toString();
            }
        });

        // to get the date of birth
        calender.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("NewApi")
            @Override
            public void onClick(View v) {
                calenderDialog.setContentView(R.layout.calender_layout);
                calenderDialog.getWindow().setLayout(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
                DatePicker datePicker = calenderDialog.findViewById(R.id.datePicker);
                datePicker.setOnDateChangedListener(new DatePicker.OnDateChangedListener() {
                    @Override
                    public void onDateChanged(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                        year = view.getYear();
                        monthOfYear = view.getMonth() + 1;
                        dayOfMonth = view.getDayOfMonth();
                        String date = dayOfMonth + "-" + monthOfYear + "-" + year;
                        edt_dob.setText(date);
                    }
                });
                calenderDialog.show();
            }
        });
        calenderDialog.dismiss();

        // to get the image
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.setContentView(R.layout.dialog_layout);
                dialog.getWindow().setLayout(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
                dialog.getWindow().setBackgroundDrawableResource(R.drawable.bg3_file);
                dialog.getWindow().setGravity(Gravity.BOTTOM);
                LinearLayout camera = dialog.findViewById(R.id.camera);
                LinearLayout gallery = dialog.findViewById(R.id.gallery);

                // get the image using camera feature
                camera.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        // check if the location permission is granted. If it is not granted, it does the request permission.
                        if (ActivityCompat.checkSelfPermission(MainActivity.this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                            ActivityCompat.requestPermissions(MainActivity.this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 111);
                            return;
                        }

                        // to get the current location of the device while taking photo
                        fusedLocationProviderClient.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, null).addOnSuccessListener(location -> {
                            if (location != null){
                                latitude = Float.parseFloat(String.valueOf(location.getLatitude()));
                                longitude = Float.parseFloat(String.valueOf(location.getLongitude()));

                                // validating the sensor values
                                StringBuilder message = new StringBuilder();
                                boolean isError = false;

                                if (!isCameraAvailable()) {
                                    message.append("❌ Camera is unavailable.\n");
                                    isError = true;
                                } else {
                                    message.append("✅ Camera is Available.\n");
                                }

                                if (!isDistanceOk()) {
                                    isError = true;
                                    message.append("❌ Object too close. Move phone away.\n");
                                } else {
                                    message.append("✅ Object Position.\n");
                                }

                                if (!isLightOk()) {
                                    isError = true;
                                    message.append("❌ Low Light. Use better lighting.\n");
                                } else {
                                    message.append("✅ Better Lighting.\n");
                                }

                                if (!isAccelOk()) {
                                    isError = true;
                                    message.append("❌ Phone not steady. Hold still.\n");
                                } else {
                                    message.append("✅ Phone steady.\n");
                                }

                                if (isLocationOk()){
                                    if (!isError) {
                                        // intent of camera
                                        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                                        startActivityForResult(intent, 123);
                                        dialog.dismiss();
                                    } else {
                                        new AlertDialog.Builder(MainActivity.this)
                                                .setTitle("Fix Before Capturing Image")
                                                .setMessage(message.toString())
                                                .setPositiveButton("OK", null)
                                                .show();
                                    }
                                }
                            }else {
                                new AlertDialog.Builder(MainActivity.this).setTitle("Required Permission")
                                        .setMessage("Please turn On your location permission. If already done came back.")
                                        .setCancelable(false)
                                        .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                                            @Override
                                            public void onClick(DialogInterface dialog, int which) {
                                                Intent intent = new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
                                                startActivity(intent);
                                            }
                                        }).show();
                            }
                        });
                    }
                });

                // get the image using gallery feature
                gallery.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialog.dismiss();
                        // intent to gallery
                        Intent intent = new Intent();
                        intent.setType("image/*");
                        intent.setAction(Intent.ACTION_GET_CONTENT);
                        startActivityForResult(Intent.createChooser(intent, "Select Picture"), 321);
                    }
                });
                dialog.show();
            }
        });

        btn_register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String address = edt_address.getText().toString();
                String dob = edt_dob.getText().toString();
                String course = edt_course.getText().toString();
                String institute = edt_college.getText().toString();
                long phone = Long.parseLong(edt_phone.getText().toString());
                String email = edt_email.getText().toString();
                String lastName = edt_lastName.getText().toString();
                String firstName = edt_firstName.getText().toString();

                // changing the imageView into bitmap
                Bitmap bitmap1 = ((BitmapDrawable) imageView.getDrawable()).getBitmap();
                // It is a class creates an Output Stream for writing data into byte array
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                // compress the bitmap image into png format
                bitmap1.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                // bitmap into bytes
                byte [] bytes = byteArrayOutputStream.toByteArray();

                Student student = new Student(firstName, lastName, dob, gender, email, phone, address, institute, course, bytes, light, proximity, accel, latitude, longitude, temp);

                insertRegistrationDetails(student, new Student.UserCallback() {
                    @Override
                    public void onSuccess(String response) {
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                Toast.makeText(MainActivity.this, response, Toast.LENGTH_SHORT).show();
                            }
                        });
                    }

                    @Override
                    public void onFailure(String response) {
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                Toast.makeText(MainActivity.this, response, Toast.LENGTH_SHORT).show();
                            }
                        });
                    }
                });
            }
        });
    }

    // detecting face
    public void faceDetection(Bitmap bitmap1) {
        // bitmap image is converted into an inputImage which is used by face detector to detect the face.
        InputImage image = InputImage.fromBitmap(bitmap1, 0);
        FaceDetectorOptions options = new FaceDetectorOptions.Builder()
                // detects face more accurately
                .setPerformanceMode(FaceDetectorOptions.PERFORMANCE_MODE_ACCURATE)
                .setClassificationMode(FaceDetectorOptions.CLASSIFICATION_MODE_NONE)
                // detects the parts of face
                .setLandmarkMode(FaceDetectorOptions.LANDMARK_MODE_ALL)
                .enableTracking()
                .build();

        FaceDetector faceDetector = FaceDetection.getClient(options);
        faceDetector.process(image).addOnSuccessListener(faces -> {
            if (faces.size() == 1){
                Toast.makeText(this, "✅ Face is Detected.", Toast.LENGTH_SHORT).show();
                imageView.setImageBitmap(bitmap);
                btn_register.setEnabled(true);
            }else if (faces.size() > 1){
                Toast.makeText(this, "❌ Too many faces are Detected.", Toast.LENGTH_SHORT).show();
                btn_register.setEnabled(false);
            }else {
                Toast.makeText(this, "❌ Face is not Detected.", Toast.LENGTH_SHORT).show();
                btn_register.setEnabled(false);
            }
        });
    }

    public boolean isCameraAvailable() {
        return getPackageManager().hasSystemFeature(PackageManager.FEATURE_CAMERA_ANY);
    }

    public boolean isDistanceOk(){
        return proximity != -1 && proximity > 0;
    }

    public boolean isLightOk(){
        return light != -1 && light > 20;
    }

    public boolean isLocationOk(){
        return latitude != 0 && longitude != 0;
    }

    public boolean isAccelOk(){
        // Using pythogorean theorem formula, calculate the accel value for xyz axes.
        accel = (float) Math.sqrt(accelValues[0] * accelValues[0] + accelValues[1] * accelValues[1] + accelValues[2] * accelValues[2]);
        // Math.abs is a method in java which is used to get the positive value
        // The difference between accel value and the gravity_earth(9.8m/s2)
        return Math.abs(accel - SensorManager.GRAVITY_EARTH) < 0.4; // 0.4 is a threshold value
    }

    @Override
    protected void onResume() {
        super.onResume();
        // register the sensors to get the sensor data
        if (lightSensor != null) {
            sensorManager.registerListener(this, lightSensor, SensorManager.SENSOR_DELAY_NORMAL);
        }

        if (proximitySensor != null){
            sensorManager.registerListener(this, proximitySensor, SensorManager.SENSOR_DELAY_NORMAL);
        }

        if (accelerometerSensor != null){
            sensorManager.registerListener(this, accelerometerSensor, SensorManager.SENSOR_DELAY_UI);
        }

        if (temperatureSensor != null){
            sensorManager.registerListener(this, temperatureSensor, SensorManager.SENSOR_DELAY_NORMAL);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        // unregistering the sensors to save battery
        sensorManager.unregisterListener(this);
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        // getting sensor data
        if (event.sensor.getType() == Sensor.TYPE_LIGHT){
            light = event.values[0];
        } else if (event.sensor.getType() == Sensor.TYPE_PROXIMITY){
            proximity = event.values[0];
        } else if (event.sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
           System.arraycopy(event.values, 0, accelValues, 0, event.values.length);
        }else if (event.sensor.getType() == Sensor.TYPE_AMBIENT_TEMPERATURE){
            temp = event.values[0];
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 123){
            Bundle extras = data.getExtras();
            bitmap = (Bitmap) extras.get("data");
            faceDetection(bitmap);
        } else if (requestCode == 321 && resultCode == RESULT_OK && data != null && data.getData() != null){
            Uri uri = data.getData();
            try {
                bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), uri);
            }catch (Exception e){
                e.printStackTrace();
            }
            faceDetection(bitmap);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults, int deviceId) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults, deviceId);
        if (requestCode == 100){
            if (grantResults.length > 0 && grantResults[0] != PackageManager.PERMISSION_GRANTED){
                Toast.makeText(this, "Permission denied.", Toast.LENGTH_SHORT).show();
            }
        }
    }

    public void insertRegistrationDetails(Student student, Student.UserCallback callback){
        student.executor.execute(new Runnable() {
            @Override
            public void run() {
                HttpURLConnection httpURLConnection = null;
                try {
                    URL url = new URL("http://192.168.10.70:8080/students/insert");
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    httpURLConnection.setRequestProperty("Accept", "application/json");
                    httpURLConnection.setDoOutput(true);

                    JSONObject jsonObject = new JSONObject();
                    jsonObject.put("imageData", student.getImage());
                    jsonObject.put("firstName", student.getFirstName());
                    jsonObject.put("lastName", student.getLastName());
                    jsonObject.put("email", student.getEmail());
                    jsonObject.put("phone", student.getMobile());
                    jsonObject.put("college", student.getCollegeName());
                    jsonObject.put("degree", student.getDegree());
                    jsonObject.put("dob", student.getDob());
                    jsonObject.put("gender", student.getGender());
                    jsonObject.put("address", student.getAddress());
                    jsonObject.put("lightData", student.getLightData());
                    jsonObject.put("proximityData", student.getProximityData());
                    jsonObject.put("accelerometerData", student.getAccelerometerData());
                    jsonObject.put("latitudeData", student.getLatitude());
                    jsonObject.put("longitudeData", student.getLongitude());
                    jsonObject.put("temperatureData", student.getTemp());

                    httpURLConnection.getOutputStream().write(jsonObject.toString().getBytes(StandardCharsets.UTF_8));

                    int responseCode = httpURLConnection.getResponseCode();
                    InputStream inputStream;
                    if (responseCode == HttpURLConnection.HTTP_CREATED){
                        inputStream = httpURLConnection.getInputStream();
                    }else {
                        inputStream = httpURLConnection.getErrorStream();
                    }

                    BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
                    StringBuilder builder = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null){
                        builder.append(line);
                    }
                    reader.close();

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
        layoutParams.setMargins(30, 50, 30, 20);
        cardViewName.setLayoutParams(layoutParams);
        cardViewName.setElevation(8);
        cardViewName.setRadius(15);

        nameLayout = new LinearLayout(this);
        nameLayout.setPadding(40, 50, 40,50);
        nameLayout.setOrientation(VERTICAL);

        TextView textView = new TextView(this);
        textView.setTextSize(16);
        textView.setText("First Name*");
        textView.setAllCaps(true);

        edt_firstName = new EditText(this);
        edt_firstName.setBackgroundResource(R.drawable.bg_edt_file);

        nameLayout.addView(textView);
        nameLayout.addView(edt_firstName);

        cardViewName.addView(nameLayout);
    }

    public void setNameLayout1(){
        cardViewName1 = new CardView(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(30, 50, 30, 20);
        cardViewName1.setLayoutParams(layoutParams);
        cardViewName1.setElevation(8);
        cardViewName1.setRadius(15);

        nameLayout1 = new LinearLayout(this);
        nameLayout1.setPadding(40, 50, 40,50);
        nameLayout1.setOrientation(VERTICAL);

        TextView textView = new TextView(this);
        textView.setTextSize(16);
        textView.setText("Last Name*");
        textView.setAllCaps(true);

        edt_lastName = new EditText(this);
        edt_lastName.setBackgroundResource(R.drawable.bg_edt_file);

        nameLayout1.addView(textView);
        nameLayout1.addView(edt_lastName);

        cardViewName1.addView(nameLayout1);
    }

    public void setEmailLayout(){
        cardViewEmail = new CardView(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(30, 50, 30, 20);
        cardViewEmail.setLayoutParams(layoutParams);
        cardViewEmail.setElevation(8);
        cardViewEmail.setRadius(15);

        emailLayout = new LinearLayout(this);
        emailLayout.setPadding(40, 50, 40,50);
        emailLayout.setOrientation(VERTICAL);

        TextView textView = new TextView(this);
        textView.setTextSize(16);
        textView.setText("Email Id*");
        textView.setAllCaps(true);

        edt_email = new EditText(this);
        edt_email.setBackgroundResource(R.drawable.bg_edt_file);

        emailLayout.addView(textView);
        emailLayout.addView(edt_email);

        cardViewEmail.addView(emailLayout);
    }

    public void setCollegeLayout(){
        cardViewCollege = new CardView(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(30, 50, 30, 20);
        cardViewCollege.setLayoutParams(layoutParams);
        cardViewCollege.setElevation(8);
        cardViewCollege.setRadius(15);

        collegeLayout = new LinearLayout(this);
        collegeLayout.setPadding(40, 50, 40,50);
        collegeLayout.setOrientation(VERTICAL);

        TextView textView = new TextView(this);
        textView.setTextSize(16);
        textView.setText("Institute Name*");
        textView.setAllCaps(true);

        edt_college = new EditText(this);
        edt_college.setBackgroundResource(R.drawable.bg_edt_file);

        collegeLayout.addView(textView);
        collegeLayout.addView(edt_college);

        cardViewCollege.addView(collegeLayout);
    }

    public void setPhoneLayout(){
        cardViewPhone = new CardView(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(30, 50, 30, 20);
        cardViewPhone.setLayoutParams(layoutParams);
        cardViewPhone.setElevation(8);
        cardViewPhone.setRadius(15);

        phoneLayout = new LinearLayout(this);
        phoneLayout.setPadding(40, 50, 40,50);
        phoneLayout.setOrientation(VERTICAL);

        TextView textView = new TextView(this);
        textView.setTextSize(16);
        textView.setText("Phone No*");
        textView.setAllCaps(true);

        edt_phone = new EditText(this);
        edt_phone.setBackgroundResource(R.drawable.bg_edt_file);
        edt_phone.setInputType(InputType.TYPE_CLASS_PHONE);

        phoneLayout.addView(textView);
        phoneLayout.addView(edt_phone);

        cardViewPhone.addView(phoneLayout);
    }

    public void setCourseName(){
        cardViewCourse = new CardView(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(30, 50, 30, 20);
        cardViewCourse.setLayoutParams(layoutParams);
        cardViewCourse.setElevation(8);
        cardViewCourse.setRadius(15);

        courseLayout = new LinearLayout(this);
        courseLayout.setPadding(40, 50, 40,50);
        courseLayout.setOrientation(VERTICAL);

        TextView textView = new TextView(this);
        textView.setTextSize(16);
        textView.setText("Course*");
        textView.setAllCaps(true);

        edt_course = new EditText(this);
        edt_course.setBackgroundResource(R.drawable.bg_edt_file);

        courseLayout.addView(textView);
        courseLayout.addView(edt_course);

        cardViewCourse.addView(courseLayout);
    }

    public void setDOBLayout(){
        cardViewDob = new CardView(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(30, 50, 30, 20);
        cardViewDob.setLayoutParams(layoutParams);
        cardViewDob.setElevation(8);
        cardViewDob.setRadius(15);

        TextView textView = new TextView(this);
        textView.setPadding(40, 50, 40,50);
        textView.setTextSize(16);
        textView.setText("DOB*");
        textView.setAllCaps(true);

        dobLayout = new LinearLayout(this);
        dobLayout.setPadding(40, 110, 40,50);
        dobLayout.setOrientation(HORIZONTAL);
        dobLayout.setGravity(Gravity.CENTER);

        edt_dob = new EditText(this);
        LinearLayout.LayoutParams layoutParams1 = new LinearLayout.LayoutParams(700, ViewGroup.LayoutParams.WRAP_CONTENT);
        edt_dob.setLayoutParams(layoutParams1);
        edt_dob.setBackgroundResource(R.drawable.bg_edt_file);

        calender = new ImageView(this);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(100, 100);
        layoutParams2.setMargins(50, 0, 0, 0);
        calender.setLayoutParams(layoutParams2);
        calender.setImageResource(R.drawable.img_3);

        dobLayout.addView(edt_dob);
        dobLayout.addView(calender);

        cardViewDob.addView(textView);
        cardViewDob.addView(dobLayout);
    }

    public void setGenderLayout(){
        cardViewGender = new CardView(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(30, 50, 30, 20);
        cardViewGender.setLayoutParams(layoutParams);
        cardViewGender.setElevation(8);
        cardViewGender.setRadius(15);

        genderLayout = new LinearLayout(this);
        genderLayout.setPadding(40, 50, 40,30);
        genderLayout.setOrientation(VERTICAL);

        TextView textView = new TextView(this);
        textView.setTextSize(16);
        textView.setText("GENDER");
        textView.setAllCaps(true);

        radioGroup = new RadioGroup(this);
        radioGroup.setPadding(0, 20, 0,30);
        radioGroup.setOrientation(HORIZONTAL);

        ColorStateList colorStateList = new ColorStateList(new int[][]{new int[] {android.R.attr.state_enabled}, new int[]{-android.R.attr.state_enabled}},
                new int[]{R.color.lviolet, R.color.black});

        btn_female = new RadioButton(this);
        btn_female.setText("Female");
        btn_female.setButtonTintList(colorStateList);
        btn_female.setId(View.generateViewId());

        btn_male = new RadioButton(this);
        btn_male.setText("Male");
        btn_male.setButtonTintList(colorStateList);
        btn_male.setId(View.generateViewId());

        btn_other = new RadioButton(this);
        btn_other.setText("Other");
        btn_other.setButtonTintList(colorStateList);
        btn_other.setId(View.generateViewId());

        radioGroup.addView(btn_female);
        radioGroup.addView(btn_male);
        radioGroup.addView(btn_other);

        genderLayout.addView(textView);
        genderLayout.addView(radioGroup);

        cardViewGender.addView(genderLayout);
    }

    public void setAddress(){
        cardViewAddress = new CardView(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(30, 50, 30, 20);
        cardViewAddress.setLayoutParams(layoutParams);
        cardViewAddress.setElevation(8);
        cardViewAddress.setRadius(15);

        addressLayout = new LinearLayout(this);
        addressLayout.setPadding(40, 50, 40,50);
        addressLayout.setOrientation(VERTICAL);

        TextView textView = new TextView(this);
        textView.setTextSize(16);
        textView.setText("Address*");
        textView.setAllCaps(true);

        edt_address = new EditText(this);
        edt_address.setBackgroundResource(R.drawable.bg_edt_file);

        addressLayout.addView(textView);
        addressLayout.addView(edt_address);

        cardViewAddress.addView(addressLayout);
    }

    public void setButtonLayout(){
        buttonLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(0,80, 0, 80);
        buttonLayout.setLayoutParams(layoutParams);
        buttonLayout.setOrientation(VERTICAL);
        buttonLayout.setGravity(Gravity.CENTER);

        btn_register = new Button(this);
        LinearLayout.LayoutParams layoutParams1 = new LinearLayout.LayoutParams(300, ViewGroup.LayoutParams.WRAP_CONTENT);
        btn_register.setLayoutParams(layoutParams1);
        btn_register.setText("register");
        btn_register.setAllCaps(true);
        btn_register.setTypeface(Typeface.DEFAULT_BOLD);
        btn_register.setBackgroundColor(getColor(R.color.lviolet));
        btn_register.setTextColor(getColor(R.color.white));

        buttonLayout.addView(btn_register);
    }

    public void setImageLayout(){
        imageLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(0, 50, 0, 0);
        imageLayout.setLayoutParams(layoutParams);
        imageLayout.setOrientation(VERTICAL);
        imageLayout.setGravity(Gravity.CENTER);

        TextView textView = new TextView(this);
        textView.setText("Register your details!");
        textView.setAllCaps(true);
        textView.setTextSize(18);
        textView.setTextColor(getColor(R.color.lviolet));
        textView.setGravity(Gravity.CENTER);
        textView.setTypeface(Typeface.DEFAULT_BOLD);

        imageView = new ImageView(this);
        imageView.setImageResource(R.drawable.img);
        LinearLayout.LayoutParams layoutParams1 = new LinearLayout.LayoutParams(400, 400);
        layoutParams1.setMargins(20, 50, 20, 0);
        imageView.setLayoutParams(layoutParams1);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);

        imageLayout.addView(textView);
        imageLayout.addView(imageView);
    }

    private void scrollLayout(){
        scrollLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        layoutParams.setMargins(20, 30, 20, 0);
        scrollLayout.setLayoutParams(layoutParams);
        scrollLayout.setOrientation(VERTICAL);
    }

    private void setParentLayout(){
        parentLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        layoutParams.setMargins(20, 80, 20, 0);
        parentLayout.setBackgroundResource(R.drawable.bg4_file);
        parentLayout.setLayoutParams(layoutParams);
        parentLayout.setOrientation(VERTICAL);

        scrollLayout.addView(imageLayout);
        scrollLayout.addView(cardViewName);
        scrollLayout.addView(cardViewName1);
        scrollLayout.addView(cardViewEmail);
        scrollLayout.addView(cardViewPhone);
        scrollLayout.addView(cardViewCollege);
        scrollLayout.addView(cardViewCourse);
        scrollLayout.addView(cardViewDob);
        scrollLayout.addView(cardViewGender);
        scrollLayout.addView(cardViewAddress);
        scrollLayout.addView(buttonLayout);

        ScrollView scrollView = new ScrollView(this);
        LinearLayout.LayoutParams layoutParams1 = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        layoutParams1.setMargins(0, 0, 0, 200);
        scrollView.setLayoutParams(layoutParams1);

        scrollView.addView(scrollLayout);
        parentLayout.addView(scrollView);
    }
}