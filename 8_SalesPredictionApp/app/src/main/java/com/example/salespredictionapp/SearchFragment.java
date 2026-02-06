package com.example.salespredictionapp;

import static android.widget.LinearLayout.HORIZONTAL;
import static android.widget.LinearLayout.VERTICAL;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import androidx.appcompat.widget.SearchView;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

public class SearchFragment extends Fragment {
    LinearLayout parentLayout, titleLayout, searchLayout;
    SearchView searchView;
    ImageView btn_back_arrow;
    RecyclerView recyclerView;
    TextView loadingTextView;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        setTitleLayout();
        setSearchLayout();
        setParentLayout();

        btn_back_arrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getActivity().startActivity(new Intent(getContext(), MainActivity.class));
            }
        });
        return parentLayout;
    }

    private void setSearchLayout(){
        searchLayout = new LinearLayout(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        layoutParams.setMargins(30, 60, 30, 30);
        searchLayout.setLayoutParams(layoutParams);
        searchLayout.setOrientation(VERTICAL);
        searchLayout.setGravity(Gravity.CENTER);

        searchView = new SearchView(getContext());
        LinearLayout.LayoutParams searchParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        searchParams.setMargins(0, 0, 0, 40);
        searchView.setLayoutParams(searchParams);
        searchView.setQueryHint("Search here...");
        searchView.setIconifiedByDefault(false);
        searchView.setBackgroundResource(R.drawable.receiver_bg);
        View view = searchView.findViewById(androidx.appcompat.R.id.search_plate);
        view.setBackground(null);
        EditText text = searchView.findViewById(androidx.appcompat.R.id.search_src_text);
        text.setTextColor(ContextCompat.getColor(getContext(), R.color.black));
        text.setHintTextColor(ContextCompat.getColor(getContext(), R.color.grey3));

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                loadingTextView.setVisibility(View.VISIBLE);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                loadingTextView.setVisibility(View.VISIBLE);
                return true;
            }
        });

        loadingTextView = new TextView(getContext());
        loadingTextView.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        loadingTextView.setText("Loading...");
        loadingTextView.setTextSize(18);
        loadingTextView.setTextColor(ContextCompat.getColor(getContext(), R.color.purple));
        loadingTextView.setGravity(Gravity.CENTER);
        loadingTextView.setTypeface(ResourcesCompat.getFont(getContext(), R.font.atkinsonhyperlegiblemono_regular));
        loadingTextView.setVisibility(View.GONE);

        recyclerView = new RecyclerView(getContext());
        recyclerView.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        searchLayout.addView(searchView);
        searchLayout.addView(loadingTextView);
        searchLayout.addView(recyclerView);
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
        txtTitle.setText("Sales Forecast Details");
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

    private void setParentLayout(){
        parentLayout = new LinearLayout(getContext());
        parentLayout.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        parentLayout.setOrientation(VERTICAL);
        parentLayout.setBackgroundResource(R.color.grey);

        parentLayout.addView(titleLayout);
        parentLayout.addView(searchLayout);
    }
}