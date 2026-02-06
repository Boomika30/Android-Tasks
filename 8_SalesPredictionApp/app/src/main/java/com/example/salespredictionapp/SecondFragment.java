package com.example.salespredictionapp;

import static android.widget.LinearLayout.VERTICAL;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;

import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;

import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

public class SecondFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        LinearLayout parentLayout = new LinearLayout(getContext());
        parentLayout.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        parentLayout.setOrientation(VERTICAL);
        parentLayout.setGravity(Gravity.CENTER);

        ImageView imageView = new ImageView(getContext());
        imageView.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        imageView.setImageResource(R.drawable.img_12);

        TextView textView = new TextView(getContext());
        textView.setText("The purpose of forecasting sales");
        Typeface typeface = ResourcesCompat.getFont(getContext(), R.font.atkinsonhyperlegiblemono_semibold);
        textView.setTextSize(20);
        textView.setTypeface(typeface);
        textView.setTextColor(Color.WHITE);
        textView.setGravity(Gravity.CENTER);

        TextView txt_description = new TextView(getContext());
        txt_description.setText("When you want to grow your business and keep it healthy long term, planning is crucial. Accurate planning and budgeting depend on an accurate sales forecast that allows you to predict future revenue and forecast sales growth.");
        txt_description.setTextSize(16);
        txt_description.setTextColor(Color.WHITE);
        Typeface typeface1 = ResourcesCompat.getFont(getContext(), R.font.atkinsonhyperlegiblemono_regular);
        txt_description.setTypeface(typeface1);
        txt_description.setLineSpacing(10f, 1.0f);
        txt_description.setGravity(Gravity.CENTER);
        txt_description.setPadding(0, 50, 0, 0);

        parentLayout.addView(imageView);
        parentLayout.addView(textView);
        parentLayout.addView(txt_description);

        return parentLayout;
    }
}