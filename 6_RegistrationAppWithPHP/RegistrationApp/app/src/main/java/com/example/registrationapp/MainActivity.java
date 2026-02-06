package com.example.registrationapp;

import static android.widget.LinearLayout.VERTICAL;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {
    RecyclerAdapter adapter;
    ArrayList<Employee> employeeList;
    ViewPager2 viewPager2;
    ExecutorService executor = Executors.newCachedThreadPool();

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

        LinearLayout parentLayout = new LinearLayout(this);
        LinearLayout.LayoutParams parentLayoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        parentLayoutParams.setMargins(0, 130, 0, 0);
        parentLayout.setLayoutParams(parentLayoutParams);
        parentLayout.setOrientation(VERTICAL);

        TextView txt_title = new TextView(this);
        txt_title.setText("List Of employee Details");
        txt_title.setTextSize(18);
        LinearLayout.LayoutParams textTitleParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        txt_title.setLayoutParams(textTitleParams);
        txt_title.setAllCaps(true);
        txt_title.setTypeface(Typeface.DEFAULT_BOLD);
        txt_title.setTextColor(getColor(R.color.violet));
        txt_title.setGravity(Gravity.CENTER_HORIZONTAL);

        viewPager2 = new ViewPager2(this);
        viewPager2.setOrientation(ViewPager2.ORIENTATION_HORIZONTAL);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(0, 0, 0, 0);
        viewPager2.setLayoutParams(layoutParams);
        employeeList = new ArrayList<>();
        adapter = new RecyclerAdapter(this, employeeList);
        viewPager2.setAdapter(adapter);

        TextView txt_count = new TextView(this);
        txt_count.setTextSize(17);
        LinearLayout.LayoutParams countLayoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        countLayoutParams.setMargins(0,0, 0, 40);
        txt_count.setLayoutParams(countLayoutParams);
        txt_count.setTextColor(getColor(R.color.lviolet));
        txt_count.setGravity(Gravity.CENTER);

        // eg : 1 of 10
        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                txt_count.animate().alpha(0f).setDuration(200).withEndAction(new Runnable() {
                    @Override
                    public void run() {
                        txt_count.setText((position+1) + " of " + employeeList.size());
                        txt_count.animate().alpha(1f).setDuration(250).start();
                    }
                }).start();
            }
        });

        parentLayout.addView(txt_title);
        parentLayout.addView(viewPager2);
        parentLayout.addView(txt_count);

        setContentView(parentLayout);

        getEmployees(new Employee.EmployeeCallback() {
            @Override
            public void onSuccess(ArrayList<Employee> employeeList, String response) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        adapter.getListItems(employeeList);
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

    public void getEmployees(Employee.EmployeeCallback callback){
        executor.execute(new Runnable() {
            @Override
            public void run() {
                HttpURLConnection httpURLConnection = null;
                try {
                    URL url = new URL("http://34.205.202.244:81/index.php");
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Accept", "application/json");

                    int responseCode = httpURLConnection.getResponseCode();

                    if (responseCode == HttpURLConnection.HTTP_OK){
                        BufferedReader reader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                        StringBuilder builder = new StringBuilder();
                        String line;
                        while ((line = reader.readLine()) != null){
                            builder.append(line);
                        }

                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                try {
                                    employeeList.clear();
                                    String message = "";
                                    int count;
                                    JSONArray jsonArray = new JSONArray(builder.toString());
                                        for (int j = 0; j < jsonArray.length(); j++) {
                                            JSONObject jsonObject = jsonArray.getJSONObject(j);
                                            JSONArray array = jsonObject.getJSONArray("content");
                                            message = jsonObject.getString("message");
                                            count = array.getInt(9);
                                            String name = array.getString(0);
                                            String email = array.getString(1);
                                            int age = array.getInt(2);
                                            String qualification = array.getString(3);
                                            String id = array.getString(6);
                                            long phone = array.getLong(5);
                                            String dob = array.getString(8);
                                            String bloodGroup = array.getString(4);
                                            String address = array.getString(7);
                                            String designation = array.getString(10);

                                            Employee employee = new Employee(name, email, age, qualification, bloodGroup, phone, id, address, dob, designation);
                                            employeeList.add(employee);
                                        }
                                        callback.onSuccess(employeeList, message);
                                }catch (Exception e){
                                    e.printStackTrace();
                                }
                            }
                        });
                    }else {
                        callback.onFailure(String.valueOf(responseCode));
                    }
                }catch (Exception e){
                    callback.onFailure(e.getMessage());
                }
            }
        });
    }
}