package com.example.salespredictionapp;

import static android.widget.LinearLayout.VERTICAL;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;

import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;

import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;

public class ThirdFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        LinearLayout parentLayout = new LinearLayout(getContext());
        parentLayout.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        parentLayout.setOrientation(VERTICAL);
        parentLayout.setGravity(Gravity.CENTER_HORIZONTAL);

        ViewFlipper viewFlipper = new ViewFlipper(getContext());
        LinearLayout.LayoutParams layoutParams1 = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams1.setMargins(0, 80, 0,0);
        viewFlipper.setLayoutParams(layoutParams1);
        viewFlipper.setAutoStart(true);
        viewFlipper.setFlipInterval(2000);

        ImageView imageView1 = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(1000, 700);
        imageView1.setLayoutParams(layoutParams);
        imageView1.setImageResource(R.drawable.img_17);
        imageView1.setScaleType(ImageView.ScaleType.CENTER_CROP);

        ImageView imageView2 = new ImageView(getContext());
        imageView2.setLayoutParams(layoutParams);
        imageView2.setImageResource(R.drawable.img_15);
        imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);

        ImageView imageView3 = new ImageView(getContext());
        imageView3.setLayoutParams(layoutParams);
        imageView3.setImageResource(R.drawable.img_16);
        imageView3.setScaleType(ImageView.ScaleType.CENTER_CROP);

        ImageView imageView4 = new ImageView(getContext());
        imageView4.setLayoutParams(layoutParams);
        imageView4.setImageResource(R.drawable.img_19);
        imageView4.setScaleType(ImageView.ScaleType.CENTER_CROP);

        viewFlipper.addView(imageView1);
        viewFlipper.addView(imageView2);
        viewFlipper.addView(imageView3);
        viewFlipper.addView(imageView4);

        TextView txt_description = new TextView(getContext());
        txt_description.setText("The sales forecasting process gives you a picture of future sales revenue so you can create accurate budgets and make better business management decisions. It’s even more important to use sales forecasting for new product launches when you anticipate sales changing significantly. With Sales predicta, you can predict sales forecasts based not only on your existing sales but also based on multiple possible scenarios so you know what kind of financial resources you’ll need before you launch.");
        txt_description.setTextSize(16);
        txt_description.setTextColor(Color.WHITE);
        Typeface typeface1 = ResourcesCompat.getFont(getContext(), R.font.atkinsonhyperlegiblemono_regular);
        txt_description.setTypeface(typeface1);
        txt_description.setLineSpacing(10f, 1.0f);
        txt_description.setGravity(Gravity.CENTER);
        txt_description.setPadding(0, 70, 0, 100);

        Button btn_start = new Button(getContext());
        btn_start.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        btn_start.setTextSize(16);
        btn_start.setText("Get Free");
        btn_start.setBackgroundColor(getContext().getColor(R.color.green));
        btn_start.setGravity(Gravity.CENTER);
        btn_start.setTextColor(Color.WHITE);
        btn_start.setPadding(50, 0, 50, 0);
        btn_start.setBackgroundResource(R.drawable.bg_button_start);

        parentLayout.addView(viewFlipper);
        parentLayout.addView(txt_description);
        parentLayout.addView(btn_start);

        btn_start.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getContext(), SalesDetailsActivity.class));
            }
        });
        return parentLayout;
    }
}