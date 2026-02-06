package com.example.salespredictionapp;

import static android.widget.LinearLayout.HORIZONTAL;
import static android.widget.LinearLayout.VERTICAL;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.icu.text.SimpleDateFormat;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import android.util.Base64;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.datepicker.MaterialPickerOnPositiveButtonClickListener;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class GraphFragment extends Fragment {
    LinearLayout parentLayout, titleLayout, searchLayout, monthGraphLayout;
    ImageView btn_back_arrow, date_search;
    ImageView customDateGraph, imageView;
    EditText edt_start_date, edt_end_date;
    ExecutorService executor = Executors.newCachedThreadPool();
    Bitmap customDateBitmap;
    TextView loadingTextView, customDateGraphTitle, txtTitle;
    ArrayList<ImageView> imageViews = new ArrayList<>();
    ArrayList<TextView> imageTitles = new ArrayList<>();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        setTitleLayout();
        setSearchLayout();
        setMonthGraphLayout();
        setParentLayout();

        displayMonthGraph(new DataFragment.Callback() {
            @Override
            public void onSuccess(String response) {
                runOnUiThreadSafe(new Runnable() {
                    @Override
                    public void run() {
                        edt_end_date.setText("");
                        edt_start_date.setText("");
                        Toast.makeText(getContext(), response, Toast.LENGTH_SHORT).show();
                    }
                });
            }

            @Override
            public void onFailure(String response) {
                runOnUiThreadSafe(new Runnable() {
                    @Override
                    public void run() {
                        Toast.makeText(getContext(), "Error: " + response, Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });

        // start date calendar
        MaterialDatePicker.Builder start_material = MaterialDatePicker.Builder.datePicker();
        start_material.setTitleText("Choose starting date");
        start_material.setTheme(R.style.DatePickerTheme);
        MaterialDatePicker<Long> start_picker = start_material.build();

        // end date calendar
        MaterialDatePicker.Builder end_material = MaterialDatePicker.Builder.datePicker();
        end_material.setTitleText("Choose ending date");
        end_material.setTheme(R.style.DatePickerTheme);
        MaterialDatePicker<Long> end_picker = end_material.build();

        edt_start_date.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                start_picker.show(getActivity().getSupportFragmentManager(), "DATE_TAG");
                start_picker.addOnPositiveButtonClickListener(new MaterialPickerOnPositiveButtonClickListener<Long>() {
                    @Override
                    public void onPositiveButtonClick(Long selected) {
                        String date = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(selected));
                        edt_start_date.setText(date);
                    }
                });
            }
        });

        edt_end_date.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                end_picker.show(getActivity().getSupportFragmentManager(), "DATE_TAG");
                end_picker.addOnPositiveButtonClickListener(new MaterialPickerOnPositiveButtonClickListener<Long>() {
                    @Override
                    public void onPositiveButtonClick(Long selected) {
                        String date = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(selected));
                        edt_end_date.setText(date);
                    }
                });
            }
        });

        date_search.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (edt_start_date.getText().toString().isEmpty() || edt_end_date.getText().toString().isEmpty()){
                    Toast.makeText(getContext(), "Please enter the dates.", Toast.LENGTH_SHORT).show();
                }else {
                    loadingTextView.setVisibility(View.VISIBLE);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                    loadingTextView.setLayoutParams(layoutParams);
                    displayCustomDateGraph(edt_start_date.getText().toString(), edt_end_date.getText().toString(), new DataFragment.Callback() {
                        @Override
                        public void onSuccess(String response) {
                            runOnUiThreadSafe(new Runnable() {
                                @Override
                                public void run() {
                                    loadingTextView.setVisibility(View.GONE);
                                    customDateGraphTitle.setVisibility(View.VISIBLE);
                                    customDateGraphTitle.setText("Predicted sales between the dates " + edt_start_date.getText().toString() + " and " + edt_end_date.getText().toString());
                                    customDateGraph.setVisibility(View.VISIBLE);
                                    byte[] bytes = Base64.decode(response, Base64.DEFAULT);
                                    customDateBitmap = BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
                                    customDateGraph.setImageBitmap(customDateBitmap);
                                    edt_end_date.setText("");
                                    edt_start_date.setText("");
                                }
                            });
                        }

                        @Override
                        public void onFailure(String response) {
                            runOnUiThreadSafe(new Runnable() {
                                @Override
                                public void run() {
                                    Toast.makeText(getContext(), response, Toast.LENGTH_SHORT).show();
                                }
                            });
                        }
                    });
                }
            }
        });

        btn_back_arrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                requireActivity().startActivity(new Intent(getContext(), MainActivity.class));
            }
        });
        return parentLayout;
    }

    private void displayMonthGraph(DataFragment.Callback callback) {
        executor.execute(new Runnable() {
            @Override
            public void run() {
                HttpURLConnection httpURLConnection = null;
                try {
                    URL url = new URL("https://whitedocs.ai/images/");
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setRequestProperty("Accept", "application/json");
                    httpURLConnection.setDoInput(true);

                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == HttpURLConnection.HTTP_OK) {
                        BufferedReader reader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                        StringBuilder builder = new StringBuilder();
                        String line;
                        while ((line = reader.readLine()) != null) {
                            builder.append(line);
                        }

                        ArrayList<Bitmap> bitmaps = new ArrayList<>();
                        ArrayList<String> titles = new ArrayList<>();
                        JSONObject jsonObject = new JSONObject(builder.toString());
                        JSONArray jsonArray = jsonObject.getJSONArray("charts");
                        Log.d("GraphFragment", "Response: " + builder.toString());
                        for (int i = 0; i < jsonArray.length(); i++) {
                            String title;
                            if (i == 0) {
                                title = "Last Month's Overall Sales";
                            } else {
                                title = "Week " + i + " Sales";
                            }
                            String imageString = jsonArray.getString(i);
                            byte[] bytes = Base64.decode(imageString, Base64.DEFAULT);
                            Bitmap bitmap = BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
                            bitmaps.add(bitmap);
                            titles.add(title);
                        }

                        runOnUiThreadSafe(new Runnable() {
                            @Override
                            public void run() {
                                try {
                                    imageViews.clear();
                                    imageTitles.clear();
                                    LinearLayout layout = (LinearLayout) ((ScrollView) monthGraphLayout.getChildAt(0)).getChildAt(0);
                                    layout.removeView(txtTitle);
                                    layout.removeView(imageView);
                                    for (int i = 0; i < bitmaps.size(); i++) {
                                        addGraphView(layout, bitmaps.get(i), titles.get(i));
                                    }
                                    loadingTextView.setVisibility(View.GONE);
                                    callback.onSuccess("Last Month Sales Forecast Analysis");
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        });
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    runOnUiThreadSafe(new Runnable() {
                        @Override
                        public void run() {
                            callback.onFailure(e.getMessage());
                        }
                    });
                } finally {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                }
            }
        });
    }

    private void displayCustomDateGraph(String start_date, String end_date, DataFragment.Callback callback){
        executor.execute(new Runnable() {
            @Override
            public void run() {
                HttpURLConnection httpURLConnection = null;
                try {
                    URL url = new URL("https://whitedocs.ai/search/");
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    httpURLConnection.setDoOutput(true);

                    JSONObject jsonObject = new JSONObject();
                    jsonObject.put("start_date", start_date);
                    jsonObject.put("end_date", end_date);

                    httpURLConnection.getOutputStream().write(jsonObject.toString().getBytes(StandardCharsets.UTF_8));
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == HttpURLConnection.HTTP_OK) {
                        BufferedReader reader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                        StringBuilder builder = new StringBuilder();
                        String line;
                        while ((line = reader.readLine()) != null){
                            builder.append(line);
                        }
                        Log.d("GraphFragment", "ResponseC: " + builder.toString());
                        JSONObject jsonObject1 = new JSONObject(builder.toString());
                        String image = jsonObject1.getString("image");
                        String prefix = "data:image/png;base64,";
                        String graphImage;
                        if (image.startsWith(prefix)){
                            graphImage = image.substring(prefix.length());
                        }else {
                            graphImage = image;
                        }

                        runOnUiThreadSafe(new Runnable() {
                            @Override
                            public void run() {
                                try {
                                    callback.onSuccess(graphImage);
                                }catch (Exception e){
                                    e.printStackTrace();
                                }
                            }
                        });
                    }
                }catch (Exception e){
                    e.printStackTrace();
                    runOnUiThreadSafe(new Runnable() {
                        @Override
                        public void run() {
                            callback.onFailure(e.getMessage());
                        }
                    });
                }finally {
                    if (httpURLConnection != null){
                        httpURLConnection.disconnect();
                    }
                }
            }
        });
    }

    public void addGraphView(LinearLayout layout, Bitmap bitmap, String title){
        txtTitle = new TextView(getContext());
        txtTitle.setText(title);
        txtTitle.setTextColor(ContextCompat.getColor(getContext(), R.color.end));
        txtTitle.setTextSize(16);
        txtTitle.setTypeface(ResourcesCompat.getFont(getContext(), R.font.atkinsonhyperlegiblemono_semibold));
        txtTitle.setPadding(20, 60, 20, 20);
        txtTitle.setGravity(Gravity.CENTER);
        layout.addView(txtTitle);
        imageTitles.add(txtTitle);

        imageView = new ImageView(getContext());
        LinearLayout.LayoutParams imgParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        imgParams.setMargins(30, 0, 30, 30);
        imageView.setLayoutParams(imgParams);
        imageView.setAdjustViewBounds(true);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageBitmap(bitmap);
        layout.addView(imageView);
        imageViews.add(imageView);
    }

    public void runOnUiThreadSafe(Runnable task){
        Activity activity = getActivity();
        if (activity != null && isAdded()){
            activity.runOnUiThread(task);
        }
    }

    private void setMonthGraphLayout(){
        monthGraphLayout = new LinearLayout(getContext());
        monthGraphLayout.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        monthGraphLayout.setOrientation(VERTICAL);
        monthGraphLayout.setGravity(Gravity.CENTER);

        ScrollView scrollView = new ScrollView(getContext());
        LinearLayout.LayoutParams scroll_layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        scroll_layoutParams.setMargins(0, 90, 0, 0);
        scrollView.setLayoutParams(scroll_layoutParams);

        LinearLayout layout = new LinearLayout(getContext());
        layout.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        layout.setOrientation(VERTICAL);

        customDateGraphTitle = new TextView(getContext());
        LinearLayout.LayoutParams title_layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        title_layoutParams.setMargins(0, 60, 0, 0);
        customDateGraphTitle.setLayoutParams(title_layoutParams);
        customDateGraphTitle.setVisibility(View.GONE);
        customDateGraphTitle.setTextColor(ContextCompat.getColor(getContext(), R.color.end));
        customDateGraphTitle.setTextSize(16);
        customDateGraphTitle.setTypeface(ResourcesCompat.getFont(getContext(), R.font.atkinsonhyperlegiblemono_semibold));
        customDateGraphTitle.setGravity(Gravity.CENTER);

        customDateGraph = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams1 = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams1.setMargins(30, 100, 30, 20);
        customDateGraph.setLayoutParams(layoutParams1);
        customDateGraph.setVisibility(View.GONE);
        customDateGraph.setImageResource(R.color.end);
        customDateGraph.setScaleType(ImageView.ScaleType.FIT_XY);

        loadingTextView = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        layoutParams2.setMargins(0, 200, 0, 0);
        loadingTextView.setLayoutParams(layoutParams2);
        loadingTextView.setText("Loading...");
        loadingTextView.setTextSize(18);
        loadingTextView.setTextColor(ContextCompat.getColor(getContext(), R.color.green));
        loadingTextView.setTypeface(ResourcesCompat.getFont(getContext(), R.font.atkinsonhyperlegiblemono_regular));
        loadingTextView.setGravity(Gravity.CENTER);

        layout.addView(loadingTextView);
        layout.addView(customDateGraphTitle);
        layout.addView(customDateGraph);

        scrollView.addView(layout);

        monthGraphLayout.addView(scrollView);
    }

    private void setSearchLayout(){
        searchLayout = new LinearLayout(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(30, 60, 30, 0);
        searchLayout.setLayoutParams(layoutParams);
        searchLayout.setOrientation(HORIZONTAL);
        searchLayout.setGravity(Gravity.CENTER_HORIZONTAL);

        Typeface typeface = ResourcesCompat.getFont(getContext(), R.font.atkinsonhyperlegiblemono_regular);

        edt_start_date = new EditText(getContext());
        edt_start_date.setLayoutParams(new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        edt_start_date.setHint("Start date");
        edt_start_date.setFocusable(false);
        edt_start_date.setCursorVisible(false);
        edt_start_date.setFocusableInTouchMode(false);
        edt_start_date.setTypeface(typeface);
        edt_start_date.setTextSize(14);
        edt_start_date.setHintTextColor(ContextCompat.getColor(getContext(), R.color.grey3));
        edt_start_date.setTextColor(ContextCompat.getColor(getContext(), R.color.black));
        edt_start_date.setBackgroundResource(R.drawable.receiver_bg);
        edt_start_date.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(getContext(), R.drawable.calendar_dots), null, null, null);
        edt_start_date.setCompoundDrawablePadding(30);
        edt_start_date.setPadding(20, 20, 20, 20);

        edt_end_date = new EditText(getContext());
        LinearLayout.LayoutParams layoutParams1 = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        layoutParams1.setMargins(20, 0, 20, 0);
        edt_end_date.setLayoutParams(layoutParams1);
        edt_end_date.setFocusable(false);
        edt_end_date.setCursorVisible(false);
        edt_end_date.setFocusableInTouchMode(false);
        edt_end_date.setTextSize(14);
        edt_end_date.setHint("End date");
        edt_end_date.setTypeface(typeface);
        edt_end_date.setHintTextColor(ContextCompat.getColor(getContext(), R.color.grey3));
        edt_end_date.setTextColor(ContextCompat.getColor(getContext(), R.color.black));
        edt_end_date.setBackgroundResource(R.drawable.receiver_bg);
        edt_end_date.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(getContext(), R.drawable.calendar_dots), null, null, null);
        edt_end_date.setCompoundDrawablePadding(30);
        edt_end_date.setPadding(20, 20, 20, 20);

        date_search = new ImageView(getContext());
        date_search.setPadding(10, 10, 10, 10);
        date_search.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.search_date_bg));
        date_search.setImageResource(R.drawable.chart_line_up);
        date_search.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.MATCH_PARENT));

        searchLayout.addView(edt_start_date);
        searchLayout.addView(edt_end_date);
        searchLayout.addView(date_search);
    }

    private void setParentLayout(){
        parentLayout = new LinearLayout(getContext());
        parentLayout.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        parentLayout.setOrientation(VERTICAL);
        parentLayout.setBackgroundResource(R.color.grey);

        parentLayout.addView(titleLayout);
        parentLayout.addView(searchLayout);
        parentLayout.addView(monthGraphLayout);
    }

    private void setTitleLayout() {
        titleLayout = new LinearLayout(getContext());
        titleLayout.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        titleLayout.setOrientation(HORIZONTAL);
        titleLayout.setPadding(20, 60, 20, 40);
        titleLayout.setBackgroundResource(R.drawable.bg_gradient1);
        titleLayout.setGravity(Gravity.CENTER);

        btn_back_arrow = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(60, 60);
        layoutParams.setMargins(0, 30, 0, 30);
        btn_back_arrow.setLayoutParams(layoutParams);
        btn_back_arrow.setImageResource(R.drawable.arrow_left);

        TextView txtTitle = new TextView(getContext());
        txtTitle.setText("Sales Forecast Analysis");
        LinearLayout.LayoutParams layoutParams1 = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams1.setMargins(20, 30, 0, 30);
        txtTitle.setLayoutParams(layoutParams1);
        txtTitle.setTextSize(22);
        Typeface typeface = ResourcesCompat.getFont(getContext(), R.font.atkinsonhyperlegiblemono_semibold);
        txtTitle.setTypeface(typeface);
        txtTitle.setTextColor(getResources().getColor(R.color.white));
        txtTitle.setGravity(Gravity.CENTER);

        titleLayout.addView(btn_back_arrow);
        titleLayout.addView(txtTitle);
    }
}