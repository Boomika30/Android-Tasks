package com.example.detailsapp;

import static android.widget.LinearLayout.VERTICAL;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.core.content.ContextCompat;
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
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {
    LinearLayout parentLayout;
    RecyclerView recyclerView;
    androidx.appcompat.widget.SearchView searchView;
    RecyclerAdapter adapter;
    ArrayList<PatientDetails> patientDetailsArrayList;
    ExecutorService executor = Executors.newCachedThreadPool();
    int page = 0;
    int size = 50;
    boolean isLoading = false;
    String currentKeyword = "";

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

        parentLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        layoutParams.setMargins(0, 0, 0, 0);
        parentLayout.setLayoutParams(layoutParams);
        parentLayout.setOrientation(VERTICAL);
        parentLayout.setBackgroundResource(R.drawable.img);

        TextView textView = new TextView(this);
        LinearLayout.LayoutParams textParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        textParams.setMargins(0, 130, 0, 0);
        textView.setLayoutParams(textParams);

        textView.setText("List of Patient details");
        textView.setTextColor(getColor(R.color.green));
        textView.setAllCaps(true);
        textView.setTextSize(17);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setGravity(Gravity.CENTER);

        GradientDrawable cardDrawable = new GradientDrawable();
        float corners = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 8, this.getResources().getDisplayMetrics());
        int radius = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 2, this.getResources().getDisplayMetrics());
        cardDrawable.setStroke(radius, ContextCompat.getColor(this, R.color.lgreen));
        cardDrawable.setCornerRadius(corners);

        searchView = new androidx.appcompat.widget.SearchView(this);
        LinearLayout.LayoutParams layoutParams1 = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams1.setMargins(50,50, 50, 50);
        searchView.setLayoutParams(layoutParams1);
        searchView.setBackground(cardDrawable);
        searchView.setQueryHint("Search here.....");
        searchView.setIconifiedByDefault(false);
        searchView.clearFocus();

        recyclerView = new RecyclerView(this);
        recyclerView.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        patientDetailsArrayList = new ArrayList<>();
        adapter = new RecyclerAdapter(this, patientDetailsArrayList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        parentLayout.addView(textView);
        parentLayout.addView(searchView);
        parentLayout.addView(recyclerView);

        setContentView(parentLayout);

        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                LinearLayoutManager layoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                if (!isLoading && layoutManager != null && layoutManager.findLastCompletelyVisibleItemPosition() == patientDetailsArrayList.size() -1){
                    page++;
                    viewPatientsDetailsList(page, currentKeyword, new PatientDetails.PatientCallback() {
                        @Override
                        public void onSuccess(ArrayList<PatientDetails> patientDetails) {
                            adapter.setFilteredList(patientDetails);
                            isLoading = false;
                        }

                        @Override
                        public void onFailure(String response) {
                            Toast.makeText(MainActivity.this, response, Toast.LENGTH_SHORT).show();
                        }
                    });
                }
            }
        });

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                int page = 0;
                currentKeyword = query;
                patientDetailsArrayList.clear();
                viewPatientsDetailsList(page, currentKeyword, new PatientDetails.PatientCallback() {
                    @Override
                    public void onSuccess(ArrayList<PatientDetails> patientDetails) {
                        adapter.setFilteredList(patientDetails);
                        isLoading = false;
                    }

                    @Override
                    public void onFailure(String response) {

                    }
                });
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                int page = 0;
                currentKeyword = newText;
                patientDetailsArrayList.clear();
                viewPatientsDetailsList(page, currentKeyword, new PatientDetails.PatientCallback() {
                    @Override
                    public void onSuccess(ArrayList<PatientDetails> patientDetails) {
                        adapter.setFilteredList(patientDetails);
                        isLoading = false;
                    }

                    @Override
                    public void onFailure(String response) {

                    }
                });
                return true;
            }
        });

        viewPatientsDetailsList(0, "", new PatientDetails.PatientCallback() {
            @Override
            public void onSuccess(ArrayList<PatientDetails> patientDetails) {
                adapter.setFilteredList(patientDetails);
                isLoading = false;
            }

            @Override
            public void onFailure(String response) {

            }
        });
    }

    private void viewPatientsDetailsList(int page, String keyword, PatientDetails.PatientCallback callback){
        isLoading = true;
        executor.execute(new Runnable() {
            @Override
            public void run() {
                HttpURLConnection httpURLConnection = null;
                try {
                    int offset = page * size;
                    int limit = size;
                    String Url;
                    if (keyword == null || keyword.isEmpty()){
                        Url = "http://137.97.183.210:8081/getPatientsDetails?offset=" + offset + "&limit=" + limit;
                    }else {
                        Url = "http://137.97.183.210:8081/getPatientsDetails?offset=" + offset + "&limit=" + limit + "&keyword=" + keyword;
                    }

                    URL url = new URL(Url);
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setRequestProperty("Accept", "application/json");

                    int responseCode = httpURLConnection.getResponseCode();

                    if (responseCode == HttpURLConnection.HTTP_OK){
                        BufferedReader reader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                        StringBuilder builder = new StringBuilder();
                        String line;
                        while((line = reader.readLine()) != null){
                            builder.append(line);
                            builder.append(line);
                        }

                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                try {
                                    JSONObject jsonObject1 = new JSONObject(builder.toString());
                                    JSONArray jsonArray = jsonObject1.getJSONArray("patientDetails");

                                    if (page == 0){
                                        patientDetailsArrayList.clear();
                                    }

                                    for (int i = 0; i < jsonArray.length(); i++) {
                                        JSONObject jsonObject = jsonArray.getJSONObject(i);
                                        String patientID = jsonObject.getString("patientID");
                                        String patientName = jsonObject.getString("patientName");
                                        int patientAge = Integer.parseInt(jsonObject.getString("patientAge"));
                                        String gender = jsonObject.getString("gender");
                                        String admittedDate = jsonObject.getString("admittedDate");
                                        String admittedReason = jsonObject.getString("admittedReason");
                                        String attenderName = jsonObject.getString("attenderName");
                                        String doctorName = jsonObject.getString("doctorName");
                                        String hospitalName = jsonObject.getString("hospitalName");
                                        String patientStatus = jsonObject.getString("patientStatus");

                                        patientDetailsArrayList.add(new PatientDetails(patientID, patientName, patientAge, gender, admittedDate, admittedReason,
                                                attenderName, doctorName, hospitalName, patientStatus));
                                    }
                                    callback.onSuccess(patientDetailsArrayList);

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