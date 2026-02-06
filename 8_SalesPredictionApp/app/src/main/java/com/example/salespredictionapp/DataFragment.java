package com.example.salespredictionapp;

import static android.graphics.drawable.GradientDrawable.RECTANGLE;
import static android.widget.LinearLayout.HORIZONTAL;
import static android.widget.LinearLayout.VERTICAL;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.icu.text.SimpleDateFormat;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;

import android.text.InputType;
import android.util.Log;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.datepicker.MaterialPickerOnPositiveButtonClickListener;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class DataFragment extends Fragment {
    LinearLayout parentLayout, titleLayout, dateLayout, customerCountLayout, leaveLayout, discountLayout, dayOfWeekLayout, storeTypeLayout, buttonLayout;
    EditText edt_occasion, edt_customerCount, edt_dayOfWeek, edt_storeType, edt_working_status;
    Button btn_save;
    RadioGroup radioGroup_discount;
    RadioButton btn_applied, btn_not_applied;
    String workingStatus, discountStatus, dayOfMonth, storeType;
    GradientDrawable drawable;
    ImageView btn_back_arrow;
    ExecutorService executor = Executors.newCachedThreadPool();
    PopupWindow popupWindow;
    String [] weekDays = {"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};
    String [] storeTypes = {"Small", "Medium", "Large"};
    String [] working = {"Working Day", "Regular Off", "Festival Day"};

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        drawable = new GradientDrawable();
        drawable.setShape(RECTANGLE);
        int data_radius = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 4, this.getResources().getDisplayMetrics());
        int stroke = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 1.5f, this.getResources().getDisplayMetrics());
        drawable.setStroke(stroke, ContextCompat.getColor(getContext(), R.color.grey1));
        drawable.setColor(ContextCompat.getColor(getContext(), R.color.white));
        drawable.setCornerRadius(data_radius);

        setTitleLayout();
        setDateLayout();
        setDayOfWeekLayout();
        setCustomerCountLayout();
        setStoreTypeLayout();
        setLeaveLayout();
        setDiscountLayout();
        setButtonLayout();
        setParentLayout();

        btn_save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    String occasion = edt_occasion.getText().toString();
                    String calendar_day  = edt_dayOfWeek.getText().toString();
                    int customerCount = Integer.parseInt(edt_customerCount.getText().toString());
                    String storeType = edt_storeType.getText().toString();

                    if (occasion.isEmpty() || calendar_day.isEmpty() || workingStatus.isEmpty() || discountStatus.isEmpty()) {
                        Toast.makeText(getContext(), "Empty fields. Please fill all the details.", Toast.LENGTH_SHORT).show();
                    }else {
                        try {
                            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                            Date date = dateFormat.parse(occasion);

                            SimpleDateFormat dayFormat = new SimpleDateFormat("EEEE", Locale.getDefault());
                            String actualDay = dayFormat.format(date);

                            if (!actualDay.equalsIgnoreCase(calendar_day)) {
                                Toast.makeText(getContext(), "Check the calendar day!", Toast.LENGTH_SHORT).show();
                                return;
                            }
                        } catch (Exception e) {
                            Toast.makeText(getContext(), "Check the calendar day!", Toast.LENGTH_SHORT).show();
                            e.printStackTrace();
                            return;
                        }
                        Sales sales = new Sales(occasion, customerCount, workingStatus, discountStatus, calendar_day, storeType);
                        insertSalesPredictionData(sales, new Callback() {
                            @Override
                            public void onSuccess(String response) {
                                runOnUiThreadSafe(new Runnable() {
                                    @Override
                                    public void run() {
                                        salesPredictionPopup("Amount: ₹" + response);
                                        edt_customerCount.setText("");
                                        edt_occasion.setText("");
                                        edt_storeType.setText("");
                                        edt_working_status.setText("");
                                        edt_dayOfWeek.setText("");
                                        btn_applied.setChecked(false);
                                        btn_not_applied.setChecked(false);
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
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "Empty fields. Please fill all the details.", Toast.LENGTH_SHORT).show();
                }
            }
        });

        MaterialDatePicker.Builder material = MaterialDatePicker.Builder.datePicker();
        material.setTitleText("Choose a date");
        material.setTheme(R.style.DatePickerTheme);
        MaterialDatePicker<Long> picker = material.build();

        edt_occasion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                picker.show(getActivity().getSupportFragmentManager(), "DATE_TAG");
                picker.addOnPositiveButtonClickListener(new MaterialPickerOnPositiveButtonClickListener<Long>() {
                    @Override
                    public void onPositiveButtonClick(Long selected) {
                        String date = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(selected));
                        edt_occasion.setText(date);
                    }
                });
            }
        });

        edt_dayOfWeek.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showPopup(view);
            }
        });

        edt_storeType.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showStoreTypePopUp(view);
            }
        });

        edt_working_status.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showWorkingPopUp(view);
            }
        });

        btn_back_arrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getActivity().startActivity(new Intent(getContext(), MainActivity.class));
            }
        });
        return parentLayout;
    }

    public void runOnUiThreadSafe(Runnable task){
        Activity activity = getActivity();
        if (activity != null && isAdded()){
            activity.runOnUiThread(task);
        }
    }

    private void salesPredictionPopup(String response) {
        LinearLayout layout = new LinearLayout(getContext());
        layout.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        layout.setOrientation(VERTICAL);
        layout.setBackgroundResource(R.drawable.bg_gradient1);
        layout.setGravity(Gravity.CENTER_HORIZONTAL);

        ImageView imageView1 = new ImageView(getContext());
        imageView1.setImageResource(R.drawable.x__2_);
        imageView1.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        LinearLayout textLayout = new LinearLayout(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(30, 30, 0, 0);
        textLayout.setLayoutParams(layoutParams);
        textLayout.setOrientation(HORIZONTAL);

        TextView textView = new TextView(getContext());
        textView.setTextSize(20);
        textView.setText("Predicted Sales Amount!");
        textView.setPadding(10, 80, 10, 10);
        textView.setTextColor(ContextCompat.getColor(getContext(), R.color.purple));
        textView.setTypeface(ResourcesCompat.getFont(getContext(), R.font.atkinsonhyperlegiblemono_semibold));
        textView.setGravity(Gravity.CENTER);

        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.img_21);
        LinearLayout.LayoutParams layoutParams1 = new LinearLayout.LayoutParams(300, 300);
        layoutParams1.setMargins(0, 150, 0, 0);
        imageView.setLayoutParams(layoutParams1);
        imageView.setAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.blink));

        TextView textView1 = new TextView(getContext());
        textView1.setText("Based on current data, we project your sales in the upcoming period as ");
        textView1.setLineSpacing(10f, 1.0f);
        textView1.setPadding(10, 80, 10, 10);
        textView1.setAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.blink));
        Typeface typeface = ResourcesCompat.getFont(getContext(), R.font.atkinsonhyperlegiblemono_medium);
        textView1.setTypeface(typeface);
        textView1.setTextSize(18);
        textView1.setGravity(Gravity.CENTER);
        textView1.setTextColor(ContextCompat.getColor(getContext(), R.color.white));

        TextView textView2 = new TextView(getContext());
        textView2.setTextSize(22);
        textView2.setText(response);
        textView2.setAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.blink));
        textView2.setPadding(10, 60, 10, 150);
        textView2.setTextColor(ContextCompat.getColor(getContext(), R.color.lblue));
        textView2.setTypeface(ResourcesCompat.getFont(getContext(), R.font.atkinsonhyperlegiblemono_semibold));
        textView2.setGravity(Gravity.CENTER);

        textLayout.addView(imageView1);
        layout.addView(textLayout);
        layout.addView(textView);
        layout.addView(imageView);
        layout.addView(textView1);
        layout.addView(textView2);

        Dialog dialog = new Dialog(getContext());
        dialog.setContentView(layout);
        imageView1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.dismiss();
            }
        });

        dialog.setCancelable(true);
        dialog.getWindow().setLayout(LinearLayout.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dialog.show();
    }

    private void showPopup(View view) {
        LayoutInflater inflater = (LayoutInflater) getActivity().getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View popUpView = inflater.inflate(R.layout.popup_day_menu, null);
        popupWindow = new PopupWindow(popUpView, view.getWidth(), LinearLayout.LayoutParams.WRAP_CONTENT, true);

        ListView listView = popUpView.findViewById(R.id.list_View);
        ArrayList<String> daysList = new ArrayList<>(Arrays.asList(weekDays));
        ListAdapter adapter = new ListAdapter(getContext(), daysList);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                dayOfMonth = (String) adapterView.getItemAtPosition(i);
                edt_dayOfWeek.setText(dayOfMonth);
                popupWindow.dismiss();
            }
        });
        popupWindow.showAsDropDown(view);
    }

    private void showStoreTypePopUp(View view) {
        LayoutInflater inflater = (LayoutInflater) getActivity().getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View popUpView = inflater.inflate(R.layout.popup_day_menu, null);
        popupWindow = new PopupWindow(popUpView, view.getWidth(), LinearLayout.LayoutParams.WRAP_CONTENT, true);

        ListView listView = popUpView.findViewById(R.id.list_View);
        ArrayList<String> storeList = new ArrayList<>(Arrays.asList(storeTypes));
        ListAdapter adapter = new ListAdapter(getContext(), storeList);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                storeType = (String) adapterView.getItemAtPosition(i);
                edt_storeType.setText(storeType);
                popupWindow.dismiss();
            }
        });
        popupWindow.showAsDropDown(view);
    }

    private void showWorkingPopUp(View view){
        LayoutInflater inflater = (LayoutInflater) getActivity().getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View popUpView = inflater.inflate(R.layout.popup_day_menu, null);
        popupWindow = new PopupWindow(popUpView, view.getWidth(), LinearLayout.LayoutParams.WRAP_CONTENT, true);

        ListView listView = popUpView.findViewById(R.id.list_View);
        ArrayList<String> workingList = new ArrayList<>(Arrays.asList(working));
        ListAdapter adapter = new ListAdapter(getContext(), workingList);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                workingStatus = (String) adapterView.getItemAtPosition(i);
                edt_working_status.setText(workingStatus);
                popupWindow.dismiss();
            }
        });
        popupWindow.showAsDropDown(view);
    }

    private void insertSalesPredictionData(Sales sales, Callback callback){
        executor.execute(new Runnable() {
            @Override
            public void run() {
                HttpURLConnection httpURLConnection = null;
                try {
                    URL url = new URL("https://whitedocs.ai/form/");
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    httpURLConnection.setDoOutput(true);

                    JSONObject jsonObject = new JSONObject();
                    jsonObject.put("sales_date", sales.getOccasion());
                    jsonObject.put("customer_count", sales.getCustomerCount());
                    jsonObject.put("holidays_type", sales.getWorkingStatus());
                    jsonObject.put("discounts", sales.getDiscountStatus());
                    jsonObject.put("sales_week", sales.getCalendarDay());
                    jsonObject.put("store_type", sales.getStoreType());

                    httpURLConnection.getOutputStream().write(jsonObject.toString().getBytes(StandardCharsets.UTF_8));
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == HttpURLConnection.HTTP_OK){
                        BufferedReader reader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                        StringBuilder builder = new StringBuilder();
                        String line;
                        while ((line = reader.readLine()) != null){
                            builder.append(line);
                        }
                        Log.d("DataFragment", "Response: " + builder.toString());
                        JSONObject jsonObject1 = new JSONObject(builder.toString());
                        final String result = jsonObject1.optString("result", "");
                        final String error = jsonObject1.optString("error", "");

                        runOnUiThreadSafe(new Runnable() {
                            @Override
                            public void run() {
                                if (!result.isEmpty()){
                                    callback.onSuccess(result);
                                } else if (!error.isEmpty()) {
                                    callback.onFailure(error);
                                }else {
                                    callback.onFailure("Unknown response");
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

    public interface Callback{
        void onSuccess(String response);
        void onFailure(String response);
    }

    private class ListAdapter extends BaseAdapter {
        Context context;
        ArrayList<String> arrayList;

        public ListAdapter(Context context, ArrayList<String> arrayList){
            this.context = context;
            this.arrayList = arrayList;
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public int getCount() {
            return arrayList.size();
        }

        @Override
        public Object getItem(int position) {
            return arrayList.get(position);
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            convertView = LayoutInflater.from(parent.getContext()).inflate(R.layout.list_item, null);
            TextView textView = convertView.findViewById(R.id.txt_list_item);
            textView.setText(arrayList.get(position));
            return convertView;
        }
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
        txtTitle.setText("Sales Forecast Data Entry");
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

    private void setDateLayout() {
        dateLayout = new LinearLayout(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(60, 80, 60, 20);
        dateLayout.setLayoutParams(layoutParams);
        dateLayout.setOrientation(VERTICAL);

        TextView textView = new TextView(getContext());
        textView.setText("Occasion");
        textView.setTextColor(ContextCompat.getColor(getContext(), R.color.black));
        textView.setPadding(0, 0, 0, 10);
        textView.setTextSize(14);
        Typeface typeface = ResourcesCompat.getFont(getContext(), R.font.atkinsonhyperlegiblemono_regular);
        textView.setTypeface(typeface);

        edt_occasion = new EditText(getContext());
        edt_occasion.setFocusable(false);
        edt_occasion.setCursorVisible(false);
        edt_occasion.setFocusableInTouchMode(false);
        edt_occasion.setHintTextColor(ContextCompat.getColor(getContext(), R.color.grey3));
        edt_occasion.setPadding(20, 32, 20, 32);
        edt_occasion.setInputType(InputType.TYPE_CLASS_DATETIME);
        edt_occasion.setTypeface(typeface);
        edt_occasion.setHint("Eg.27-11-2025");
        edt_occasion.setTextColor(ContextCompat.getColor(getContext(), R.color.black));
        edt_occasion.setTextSize(16);
        edt_occasion.setBackground(drawable);
        edt_occasion.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(getContext(), R.drawable.calendar_dots), null, null, null);
        edt_occasion.setCompoundDrawablePadding(30);

        dateLayout.addView(textView);
        dateLayout.addView(edt_occasion);
    }

    private void setCustomerCountLayout(){
        customerCountLayout = new LinearLayout(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(60, 60, 60, 20);
        customerCountLayout.setLayoutParams(layoutParams);
        customerCountLayout.setOrientation(VERTICAL);

        TextView textView = new TextView(getContext());
        textView.setText("Number of paying customers");
        textView.setTextSize(14);
        textView.setTextColor(ContextCompat.getColor(getContext(), R.color.black));
        textView.setPadding(0, 0, 0, 10);
        Typeface typeface = ResourcesCompat.getFont(getContext(), R.font.atkinsonhyperlegiblemono_regular);
        textView.setTypeface(typeface);

        edt_customerCount = new EditText(getContext());
        edt_customerCount.setBackground(drawable);
        edt_customerCount.setPadding(20, 32, 20, 32);
        edt_customerCount.setInputType(InputType.TYPE_CLASS_NUMBER);
        edt_customerCount.setTypeface(typeface);
        edt_customerCount.setTextSize(16);
        edt_customerCount.setHintTextColor(ContextCompat.getColor(getContext(), R.color.grey3));
        edt_customerCount.setTextColor(ContextCompat.getColor(getContext(), R.color.black));
        edt_customerCount.setHint("Eg.45");
        edt_customerCount.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(getContext(), R.drawable.users), null, null, null);
        edt_customerCount.setCompoundDrawablePadding(30);

        customerCountLayout.addView(textView);
        customerCountLayout.addView(edt_customerCount);
    }

    private void setStoreTypeLayout(){
        storeTypeLayout = new LinearLayout(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(60, 60, 60, 20);
        storeTypeLayout.setLayoutParams(layoutParams);
        storeTypeLayout.setOrientation(VERTICAL);

        TextView textView = new TextView(getContext());
        textView.setText("Store type");
        textView.setTextColor(ContextCompat.getColor(getContext(), R.color.black));
        textView.setPadding(0, 0, 0, 10);
        textView.setTextSize(14);
        Typeface typeface = ResourcesCompat.getFont(getContext(), R.font.atkinsonhyperlegiblemono_regular);
        textView.setTypeface(typeface);

        edt_storeType = new EditText(getContext());
        edt_storeType.setFocusable(false);
        edt_storeType.setCursorVisible(false);
        edt_storeType.setFocusableInTouchMode(false);
        edt_storeType.setPadding(20, 32, 20, 32);
        edt_storeType.setInputType(InputType.TYPE_CLASS_TEXT);
        edt_storeType.setTypeface(typeface);
        edt_storeType.setTextColor(ContextCompat.getColor(getContext(), R.color.black));
        edt_storeType.setHint("Eg.Medium");
        edt_storeType.setHintTextColor(ContextCompat.getColor(getContext(), R.color.grey3));
        edt_storeType.setTextSize(16);
        edt_storeType.setBackground(drawable);
        edt_storeType.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(getContext(), R.drawable.storefront), null, null, null);
        edt_storeType.setCompoundDrawablePadding(30);

        storeTypeLayout.addView(textView);
        storeTypeLayout.addView(edt_storeType);
    }

    private void setDayOfWeekLayout(){
        dayOfWeekLayout = new LinearLayout(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(60, 60, 60, 20);
        dayOfWeekLayout.setLayoutParams(layoutParams);
        dayOfWeekLayout.setOrientation(VERTICAL);

        TextView textView = new TextView(getContext());
        textView.setText("Calendar day");
        textView.setTextColor(ContextCompat.getColor(getContext(), R.color.black));
        textView.setPadding(0, 0, 0, 10);
        textView.setTextSize(14);
        Typeface typeface = ResourcesCompat.getFont(getContext(), R.font.atkinsonhyperlegiblemono_regular);
        textView.setTypeface(typeface);

        edt_dayOfWeek = new EditText(getContext());
        edt_dayOfWeek.setFocusable(false);
        edt_dayOfWeek.setCursorVisible(false);
        edt_dayOfWeek.setFocusableInTouchMode(false);
        edt_dayOfWeek.setHintTextColor(ContextCompat.getColor(getContext(), R.color.grey3));
        edt_dayOfWeek.setPadding(20, 32, 20, 32);
        edt_dayOfWeek.setInputType(InputType.TYPE_CLASS_TEXT);
        edt_dayOfWeek.setTypeface(typeface);
        edt_dayOfWeek.setTextSize(16);
        edt_dayOfWeek.setTextColor(ContextCompat.getColor(getContext(), R.color.black));
        edt_dayOfWeek.setHint("Eg.Sunday");
        edt_dayOfWeek.setBackground(drawable);
        edt_dayOfWeek.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(getContext(), R.drawable.calendar_dot__1_), null, null, null);
        edt_dayOfWeek.setCompoundDrawablePadding(30);

        dayOfWeekLayout.addView(textView);
        dayOfWeekLayout.addView(edt_dayOfWeek);
    }

    private void setLeaveLayout(){
        leaveLayout = new LinearLayout(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(60, 60, 60, 20);
        leaveLayout.setLayoutParams(layoutParams);
        leaveLayout.setOrientation(VERTICAL);

        TextView textView = new TextView(getContext());
        textView.setText("Working status");
        textView.setTextColor(ContextCompat.getColor(getContext(), R.color.black));
        textView.setPadding(0, 0, 0, 10);
        textView.setTextSize(14);
        Typeface typeface = ResourcesCompat.getFont(getContext(), R.font.atkinsonhyperlegiblemono_regular);
        textView.setTypeface(typeface);

        edt_working_status = new EditText(getContext());
        edt_working_status.setFocusable(false);
        edt_working_status.setCursorVisible(false);
        edt_working_status.setHintTextColor(ContextCompat.getColor(getContext(), R.color.grey3));
        edt_working_status.setTextColor(ContextCompat.getColor(getContext(), R.color.black));
        edt_working_status.setFocusableInTouchMode(false);
        edt_working_status.setPadding(20, 32, 20, 32);
        edt_working_status.setInputType(InputType.TYPE_CLASS_TEXT);
        edt_working_status.setTypeface(typeface);
        edt_working_status.setHint("Eg.Working day");
        edt_working_status.setTextSize(16);
        edt_working_status.setBackground(drawable);
        edt_working_status.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(getContext(), R.drawable.user_circle_check), null, null, null);
        edt_working_status.setCompoundDrawablePadding(30);

        leaveLayout.addView(textView);
        leaveLayout.addView(edt_working_status);
    }

    private void setDiscountLayout(){
        discountLayout = new LinearLayout(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(60, 60, 60, 20);
        discountLayout.setLayoutParams(layoutParams);
        discountLayout.setOrientation(VERTICAL);

        TextView textView = new TextView(getContext());
        textView.setText("Discount status");
        textView.setTextColor(ContextCompat.getColor(getContext(), R.color.black));
        textView.setTextSize(14);
        Typeface typeface = ResourcesCompat.getFont(getContext(), R.font.atkinsonhyperlegiblemono_regular);
        textView.setTypeface(typeface);

        radioGroup_discount = new RadioGroup(getContext());
        radioGroup_discount.setPadding(0, 20, 0,20);
        radioGroup_discount.setOrientation(HORIZONTAL);

        ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{-android.R.attr.state_enabled}, new int[]{android.R.attr.state_enabled}},
                new int[]{Color.BLACK, ContextCompat.getColor(getContext(), R.color.purple)});

        btn_applied = new RadioButton(getContext());
        btn_applied.setText("Applied");
        btn_applied.setTextColor(ContextCompat.getColor(getContext(), R.color.black));
        btn_applied.setButtonTintList(colorStateList);
        btn_applied.setTextSize(14);
        btn_applied.setTypeface(typeface);
        btn_applied.setId(View.generateViewId());

        btn_not_applied = new RadioButton(getContext());
        btn_not_applied.setText("Not Applied");
        LinearLayout.LayoutParams layoutParams1 = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams1.setMargins(50, 0, 0, 0);
        btn_not_applied.setLayoutParams(layoutParams1);
        btn_not_applied.setButtonTintList(colorStateList);
        btn_not_applied.setTextSize(14);
        btn_not_applied.setTextColor(ContextCompat.getColor(getContext(), R.color.black));
        btn_not_applied.setTypeface(typeface);
        btn_not_applied.setId(View.generateViewId());

        radioGroup_discount.addView(btn_applied);
        radioGroup_discount.addView(btn_not_applied);

        radioGroup_discount.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull RadioGroup radioGroup, int i) {
                RadioButton selected = radioGroup.findViewById(i);
                discountStatus = selected.getText().toString();
            }
        });

        discountLayout.addView(textView);
        discountLayout.addView(radioGroup_discount);
    }

    public void setButtonLayout() {
        buttonLayout = new LinearLayout(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(0, 60, 0, 80);
        buttonLayout.setLayoutParams(layoutParams);
        buttonLayout.setOrientation(VERTICAL);
        buttonLayout.setGravity(Gravity.CENTER);

        GradientDrawable data_drawable = new GradientDrawable();
        data_drawable.setShape(RECTANGLE);
        int data_radius = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 4, this.getResources().getDisplayMetrics());
        data_drawable.setColor(ContextCompat.getColor(getContext(), R.color.green));
        data_drawable.setCornerRadius(data_radius);

        btn_save = new Button(getContext());
        LinearLayout.LayoutParams layoutParams1 = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams1.setMargins(60, 0, 60, 0);
        btn_save.setLayoutParams(layoutParams1);
        btn_save.setText("save");
        Typeface typeface = ResourcesCompat.getFont(getContext(), R.font.atkinsonhyperlegiblemono_semibold);
        btn_save.setTypeface(typeface);
        btn_save.setTextSize(14);
        btn_save.setAllCaps(true);
        btn_save.setTypeface(Typeface.DEFAULT_BOLD);
        btn_save.setBackgroundResource(R.drawable.bg_button);
        btn_save.setTextColor(ContextCompat.getColor(getContext(), R.color.white));

        buttonLayout.addView(btn_save);
    }

    private void setParentLayout(){
        parentLayout = new LinearLayout(getContext());
        parentLayout.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        parentLayout.setOrientation(VERTICAL);
        parentLayout.setBackgroundResource(R.color.grey);

        ScrollView scrollView = new ScrollView(getContext());
        scrollView.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        LinearLayout layout = new LinearLayout(getContext());
        layout.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        layout.setOrientation(VERTICAL);

        layout.addView(dateLayout);
        layout.addView(dayOfWeekLayout);
        layout.addView(customerCountLayout);
        layout.addView(storeTypeLayout);
        layout.addView(leaveLayout);
        layout.addView(discountLayout);
        layout.addView(buttonLayout);

        scrollView.addView(layout);
        parentLayout.addView(titleLayout);
        parentLayout.addView(scrollView);
    }
}