package com.example.salespredictionapp;

import static android.graphics.drawable.GradientDrawable.RECTANGLE;
import static android.widget.LinearLayout.HORIZONTAL;
import static android.widget.LinearLayout.VERTICAL;

import static com.example.salespredictionapp.MessageAdapter.RECEIVER;
import static com.example.salespredictionapp.MessageAdapter.SENDER;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FirstFragment extends Fragment {
    EditText editText;
    ImageView send_Image;
    ExecutorService executor = Executors.newCachedThreadPool();
    RecyclerView recyclerView;
    MessageAdapter adapter;
    ArrayList<Message> messageList = new ArrayList<>();
    ArrayList<String> questions = new ArrayList<>();
    ChipGroup chipGroup;
    Chip chip;
    LinearLayout optionsLayout;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        LinearLayout parentLayout = new LinearLayout(getContext());
        parentLayout.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        parentLayout.setOrientation(VERTICAL);
        parentLayout.setGravity(Gravity.CENTER);

        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        imageView.setLayoutParams(layoutParams);
        imageView.setImageResource(R.drawable.img_13);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);

        TextView textView = new TextView(getContext());
        textView.setText("Sales Forecasting");
        Typeface typeface = ResourcesCompat.getFont(getContext(), R.font.atkinsonhyperlegiblemono_semibold);
        textView.setTextSize(20);
        textView.setTypeface(typeface);
        textView.setTextColor(Color.WHITE);
        textView.setGravity(Gravity.CENTER);

        TextView txt_description = new TextView(getContext());
        txt_description.setText("Sales predicta is an easy-to-use software that helps you calculate and forecast future sales so you can manage your expenses more efficiently");
        txt_description.setTextSize(16);
        Typeface typeface1 = ResourcesCompat.getFont(getContext(), R.font.atkinsonhyperlegiblemono_regular);
        txt_description.setTypeface(typeface1);
        txt_description.setTextColor(Color.WHITE);
        txt_description.setLineSpacing(10f, 1.0f);
        txt_description.setGravity(Gravity.CENTER);
        txt_description.setPadding(0, 50, 0, 0);

        LinearLayout chatbotLayout = new LinearLayout(getContext());
        LinearLayout.LayoutParams layoutParams1 = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams1.setMargins(30, 80, 0, 0);
        chatbotLayout.setLayoutParams(layoutParams1);
        chatbotLayout.setOrientation(HORIZONTAL);
        chatbotLayout.setGravity(Gravity.END);

        ImageView chatbot_image = new ImageView(getContext());
        chatbot_image.setLayoutParams(new LinearLayout.LayoutParams(150, 150));
        chatbot_image.setImageResource(R.drawable.chat_circle_dots_fill__1_);

        chatbotLayout.addView(chatbot_image);

        parentLayout.addView(imageView);
        parentLayout.addView(textView);
        parentLayout.addView(txt_description);
        parentLayout.addView(chatbotLayout);

        chatbot_image.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setChatLayout();
            }
        });
        return parentLayout;
    }

    private void displayOptions() {
        recyclerView.setVisibility(View.GONE);
        for (String option : questions) {
            chip = new Chip(getContext());
            chip.setText(option);
            chip.setTextColor(ContextCompat.getColor(getContext(), R.color.black));
            chip.setChipBackgroundColorResource(R.color.chip_color);
            chip.setCheckable(true);
            chip.setClickable(true);

            chip.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(@NonNull CompoundButton compoundButton, boolean b) {
                    if (b) {
                        String option = compoundButton.getText().toString();
                        optionsLayout.setVisibility(View.GONE);
                        recyclerView.setVisibility(View.VISIBLE);
                        messageList.add(new Message(option, SENDER));
                        adapter.notifyDataSetChanged();
                        recyclerView.scrollToPosition(messageList.size() - 1);
                        sendMessage(option, new DataFragment.Callback() {
                            @Override
                            public void onSuccess(String response) {
                                runOnUiThreadSafe(new Runnable() {
                                    @Override
                                    public void run() {
                                        messageList.add(new Message(response, RECEIVER));
                                        adapter.notifyDataSetChanged();
                                        recyclerView.scrollToPosition(messageList.size() - 1);
                                        editText.setText("");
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
                    }
                }
            });
            chipGroup.addView(chip);
        }
    }

    public void runOnUiThreadSafe(Runnable task){
        Activity activity = getActivity();
        if (activity != null && isAdded()){
            activity.runOnUiThread(task);
        }
    }

    public void setChatLayout(){
        RelativeLayout layout = new RelativeLayout(getContext());
        layout.setLayoutParams(new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        layout.setBackgroundColor(getContext().getColor(R.color.llblue));

        LinearLayout headerLayout = new LinearLayout(getContext());
        headerLayout.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        headerLayout.setOrientation(HORIZONTAL);
        headerLayout.setPadding(40, 40, 40, 40);
        headerLayout.setBackgroundResource(R.drawable.bg_gradient1);
        headerLayout.setGravity(Gravity.CENTER_VERTICAL);
        headerLayout.setId(View.generateViewId());

        CardView cardView = new CardView(getContext());
        cardView.setLayoutParams(new LinearLayout.LayoutParams(100, 100));
        cardView.setRadius(180);
        cardView.setCardElevation(0);

        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.img_23);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        imageView.setLayoutParams(layoutParams);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);

        cardView.addView(imageView);

        TextView textView = new TextView(getContext());
        textView.setText("Predicta");
        textView.setTextColor(ContextCompat.getColor(getContext(), R.color.white));
        textView.setGravity(Gravity.CENTER);
        textView.setTextSize(20);
        textView.setPadding(50, 0, 0, 0);

        LinearLayout exitLayout = new LinearLayout(getContext());
        exitLayout.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        exitLayout.setOrientation(HORIZONTAL);
        exitLayout.setGravity(Gravity.END);

        ImageView exit_Image = new ImageView(getContext());
        exit_Image.setImageResource(R.drawable.x__2_);
        exit_Image.setLayoutParams(layoutParams);
        exit_Image.setScaleType(ImageView.ScaleType.CENTER_CROP);

        exitLayout.addView(exit_Image);

        headerLayout.addView(cardView);
        headerLayout.addView(textView);
        headerLayout.addView(exitLayout);

        RelativeLayout.LayoutParams layoutParams1 = new RelativeLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams1.addRule(RelativeLayout.ALIGN_PARENT_BOTTOM);

        GradientDrawable drawable = new GradientDrawable();
        drawable.setShape(RECTANGLE);
        int data_radius = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 8, this.getResources().getDisplayMetrics());
        int stroke = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 2, this.getResources().getDisplayMetrics());
        drawable.setStroke(stroke, ContextCompat.getColor(getContext(), R.color.grey1));
        drawable.setColor(ContextCompat.getColor(getContext(), R.color.white));
        drawable.setCornerRadius(data_radius);

        LinearLayout messageLayout = new LinearLayout(getContext());
        messageLayout.setLayoutParams(layoutParams1);
        messageLayout.setPadding(40, 40, 40, 40);
        messageLayout.setOrientation(HORIZONTAL);
        messageLayout.setGravity(Gravity.BOTTOM);
        messageLayout.setId(View.generateViewId());

        CardView cardView1 = new CardView(getContext());
        cardView1.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        cardView1.setRadius(8);

        LinearLayout edtLayout = new LinearLayout(getContext());
        edtLayout.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        edtLayout.setOrientation(HORIZONTAL);
        edtLayout.setGravity(Gravity.CENTER_VERTICAL);

        editText = new EditText(getContext());
        editText.setLayoutParams(new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f));
        editText.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.white));
        editText.setPadding(30, 30, 30, 30);
        editText.setHint("Ask me anything...");
        editText.setTextColor(ContextCompat.getColor(getContext(), R.color.black));

        LinearLayout sendLayout = new LinearLayout(getContext());
        sendLayout.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.MATCH_PARENT));
        sendLayout.setOrientation(HORIZONTAL);
        sendLayout.setGravity(Gravity.CENTER);
        sendLayout.setPadding(0, 0, 20, 0);
        sendLayout.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.white));

        send_Image = new ImageView(getContext());
        send_Image.setImageResource(R.drawable.paper_plane_tilt);
        send_Image.setLayoutParams(layoutParams);
        send_Image.setScaleType(ImageView.ScaleType.CENTER_CROP);

        sendLayout.addView(send_Image);

        edtLayout.addView(editText);
        edtLayout.addView(sendLayout);

        cardView1.addView(edtLayout);

        messageLayout.addView(cardView1);

        recyclerView = new RecyclerView(getContext());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams2.addRule(RelativeLayout.BELOW, headerLayout.getId());
        layoutParams2.addRule(RelativeLayout.ABOVE, messageLayout.getId());
        recyclerView.setLayoutParams(layoutParams2);
        messageList = new ArrayList<>();
        adapter = new MessageAdapter(getContext(), messageList);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        optionsLayout = new LinearLayout(getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams3.setMargins(30, 200, 30, 0);
        optionsLayout.setLayoutParams(layoutParams3);
        optionsLayout.setOrientation(VERTICAL);
        optionsLayout.setGravity(Gravity.CENTER);
        optionsLayout.setVisibility(View.VISIBLE);

        TextView textView1 = new TextView(getContext());
        textView1.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        textView1.setTextColor(ContextCompat.getColor(getContext(), R.color.purple));
        textView1.setText("How can i help you ?");
        textView1.setTypeface(ResourcesCompat.getFont(getContext(), R.font.atkinsonhyperlegiblemono_medium));
        textView1.setTextSize(18);
        textView1.setPadding(0, 0, 0, 20);

        chipGroup = new ChipGroup(getContext());
        chipGroup.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        optionsLayout.addView(textView1);
        optionsLayout.addView(chipGroup);

        layout.addView(headerLayout);
        layout.addView(optionsLayout);
        layout.addView(recyclerView);
        layout.addView(messageLayout);

        Dialog dialog = new Dialog(getContext());
        dialog.setCancelable(true);
        dialog.setContentView(layout);
        dialog.getWindow().setLayout(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT);

        sendMessage("", new DataFragment.Callback() {
            @Override
            public void onSuccess(String response) {
                runOnUiThreadSafe(new Runnable() {
                    @Override
                    public void run() {
                        displayOptions();
                    }
                });
            }

            @Override
            public void onFailure(String response) {
                runOnUiThreadSafe(new Runnable() {
                    @Override
                    public void run() {
                        Toast.makeText(getContext(), "Error in loading the response", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });

        exit_Image.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        dialog.show();

        send_Image.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                optionsLayout.setVisibility(View.GONE);
                recyclerView.setVisibility(View.VISIBLE);
                messageList.add(new Message(editText.getText().toString(), SENDER));
                adapter.notifyDataSetChanged();
                recyclerView.scrollToPosition(messageList.size() -1);
                sendMessage(editText.getText().toString(), new DataFragment.Callback() {
                    @Override
                    public void onSuccess(String response) {
                        runOnUiThreadSafe(new Runnable() {
                            @Override
                            public void run() {
                                messageList.add(new Message(response, RECEIVER));
                                adapter.notifyDataSetChanged();
                                recyclerView.scrollToPosition(messageList.size() -1);
                                editText.setText("");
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
            }
        });
    }

    private void sendMessage(String message, DataFragment.Callback callback) {
        executor.execute(new Runnable() {
            @Override
            public void run() {
                HttpURLConnection httpURLConnection = null;
                try {
                    URL url = new URL("https://whitedocs.ai:4433/2_ChatBot.php");
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    httpURLConnection.setDoOutput(true);

                    if (!message.isEmpty()){
                        JSONObject jsonObject = new JSONObject();
                        jsonObject.put("msg", message);
                        httpURLConnection.getOutputStream().write(jsonObject.toString().getBytes(StandardCharsets.UTF_8));
                    }

                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == HttpURLConnection.HTTP_OK) {
                        BufferedReader reader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                        StringBuilder builder = new StringBuilder();
                        String line;
                        while ((line = reader.readLine()) != null){
                            builder.append(line);
                        }

                        Log.d("FirstFragment", "Response: " + builder.toString());
                        JSONObject jsonObject = new JSONObject(builder.toString());
                        ArrayList<String> parsedQuestions = new ArrayList<>();
                        String response_message = jsonObject.optString("message", "No response message");
                        try {
                            if (jsonObject.has("questions")) {
                                JSONArray jsonArray = jsonObject.getJSONArray("questions");
                                for (int i = 0; i < jsonArray.length(); i++) {
                                    String question = jsonArray.getString(i);
                                    parsedQuestions.add(question);
                                }
                            }
                            runOnUiThreadSafe(new Runnable() {
                                @Override
                                public void run() {
                                    questions.clear();
                                    questions.addAll(parsedQuestions);
                                    callback.onSuccess(response_message);
                                }
                            });
                        }catch (Exception e){
                            e.printStackTrace();
                            runOnUiThreadSafe(new Runnable() {
                                @Override
                                public void run() {
                                    callback.onFailure(e.getMessage());
                                }
                            });
                        }
                    }
                }catch (Exception e){
                    e.printStackTrace();
                    runOnUiThreadSafe(new Runnable() {
                        @Override
                        public void run() {
                            callback.onFailure(e.getMessage());
                        }
                    });
                }
            }
        });
    }
}