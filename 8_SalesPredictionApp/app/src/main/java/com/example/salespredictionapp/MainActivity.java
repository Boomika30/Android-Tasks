package com.example.salespredictionapp;

import static android.widget.LinearLayout.VERTICAL;

import static com.google.android.material.tabs.TabLayout.INDICATOR_GRAVITY_BOTTOM;
import static com.google.android.material.tabs.TabLayout.MODE_FIXED;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {
    LinearLayout parentLayout;
    ViewPager2 viewPager2;
    TabLayout tabLayout;
    ViewPagerAdapter adapter;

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
        setParentLayout();
        setContentView(parentLayout);

        List<Fragment> fragments = Arrays.asList(new FirstFragment(), new SecondFragment(), new ThirdFragment());
        adapter = new ViewPagerAdapter(this, fragments);
        viewPager2.setAdapter(adapter);

        new TabLayoutMediator(tabLayout, viewPager2, (tab, i) -> {
            View view = new View(this);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(20, 20);
            view.setLayoutParams(layoutParams);
            view.setBackgroundResource(R.drawable.dot_unselected);
            tab.setCustomView(view);
        }).attach();

        TabLayout.Tab defaultTab = tabLayout.getTabAt(0);
        if (defaultTab != null && defaultTab.getCustomView() != null){
            defaultTab.getCustomView().setBackgroundResource(R.drawable.dot_selected);
        }

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                View view = tab.getCustomView();
                if (view != null){
                    view.setBackgroundResource(R.drawable.dot_selected);
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
                View view = tab.getCustomView();
                if (view != null){
                    view.setBackgroundResource(R.drawable.dot_unselected);
                }
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {

            }
        });
    }

    private void setParentLayout() {
        parentLayout = new LinearLayout(this);
        parentLayout.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        parentLayout.setOrientation(VERTICAL);
        parentLayout.setBackgroundResource(R.drawable.bg_gradient1);
        parentLayout.setGravity(Gravity.CENTER_HORIZONTAL);

        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams1 = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        layoutParams1.setMargins(30, 100, 30, 0);
        linearLayout.setLayoutParams(layoutParams1);
        linearLayout.setOrientation(VERTICAL);
        linearLayout.setGravity(Gravity.CENTER);

        LinearLayout txtLayout = new LinearLayout(this);
        txtLayout.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        txtLayout.setOrientation(VERTICAL);
        txtLayout.setGravity(Gravity.START);

        TextView textView = new TextView(this);
        LinearLayout.LayoutParams layout_Params = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layout_Params.setMargins(0, 30, 0, 0);
        textView.setLayoutParams(layout_Params);
        textView.setTextSize(16);
        textView.setText("Sales Predicta!");
        textView.setTextColor(Color.WHITE);
        Typeface typeface = ResourcesCompat.getFont(this, R.font.atkinsonhyperlegiblemono_semibold);
        textView.setTypeface(typeface);
        textView.setGravity(Gravity.START);

        View view = new View(this);
        view.setLayoutParams(new LinearLayout.LayoutParams(400, 3));
        view.setBackgroundResource(R.color.white);

        txtLayout.addView(textView);
        txtLayout.addView(view);

        viewPager2 = new ViewPager2(this);
        LinearLayout.LayoutParams view_layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f);
        viewPager2.setLayoutParams(view_layoutParams);

        tabLayout = new TabLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(0, 0, 0, 100);
        tabLayout.setLayoutParams(layoutParams);
        tabLayout.setTabMode(MODE_FIXED);
        tabLayout.setBackgroundColor(Color.TRANSPARENT);
        tabLayout.setSelectedTabIndicator(null);
        tabLayout.setSelectedTabIndicatorHeight(0);
        tabLayout.setSelectedTabIndicatorColor(Color.TRANSPARENT);

        linearLayout.addView(txtLayout);
        linearLayout.addView(viewPager2);
        linearLayout.addView(tabLayout);

        parentLayout.addView(linearLayout);
    }

    public class ViewPagerAdapter extends FragmentStateAdapter {
        private List<Fragment> fragments;

        public ViewPagerAdapter(@NonNull FragmentActivity fragmentActivity, List<Fragment> fragments) {
            super(fragmentActivity);
            this.fragments = fragments;
        }

        @NonNull
        @Override
        public Fragment createFragment(int position) {
            return fragments.get(position);
        }

        @Override
        public int getItemCount() {
            return fragments.size();
        }
    }
}