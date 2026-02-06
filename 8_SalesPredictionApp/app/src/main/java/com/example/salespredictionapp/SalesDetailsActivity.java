package com.example.salespredictionapp;

import static android.widget.LinearLayout.VERTICAL;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class SalesDetailsActivity extends AppCompatActivity {
    LinearLayout parentLayout;
    ViewPager2 viewPager2;
    BottomNavigationView bottomNavigationView;
    BottomAdapter adapter ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sales_details);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        setParentLayout();
        setContentView(parentLayout);

        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                if (menuItem.getItemId() == R.id.data){
                    viewPager2.setCurrentItem(0, true);
                    return true;
                } else if (menuItem.getItemId() == R.id.graph) {
                    viewPager2.setCurrentItem(1, true);
                    return true;
                }else if (menuItem.getItemId() == R.id.search){
                    viewPager2.setCurrentItem(2, true);
                    return true;
                }else {
                    Toast.makeText(SalesDetailsActivity.this, "Something went wrong...", Toast.LENGTH_SHORT).show();
                }
                return true;
            }
        });

        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                if (position == 0){
                    bottomNavigationView.setSelectedItemId(R.id.data);
                }else if (position == 1){
                    bottomNavigationView.setSelectedItemId(R.id.graph);
                }else if (position == 2){
                    bottomNavigationView.setSelectedItemId(R.id.search);
                }else {
                    bottomNavigationView.setSelectedItemId(R.id.data);
                }
            }
        });
    }

    public void setParentLayout(){
        parentLayout = new LinearLayout(this);
        parentLayout.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        parentLayout.setOrientation(VERTICAL);

        viewPager2 = new ViewPager2(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 0, 1.0f);
        viewPager2.setLayoutParams(layoutParams);
        adapter = new BottomAdapter(this);
        viewPager2.setAdapter(adapter);

        bottomNavigationView = new BottomNavigationView(this);
        bottomNavigationView.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        Menu menu = bottomNavigationView.getMenu();
        bottomNavigationView.setBackgroundResource(R.drawable.bg_gradient1);
        bottomNavigationView.setItemActiveIndicatorColor(ContextCompat.getColorStateList(this, R.color.pink));
        bottomNavigationView.setItemIconTintList(ContextCompat.getColorStateList(this, R.color.nav_icon_bg));

        menu.add(Menu.NONE, R.id.data, Menu.NONE, "Data").setIcon(R.drawable.user__1_);
        menu.add(Menu.NONE, R.id.graph, Menu.NONE, "Graph").setIcon(R.drawable.presentation_chart__1_);
        menu.add(Menu.NONE, R.id.search, Menu.NONE, "Search").setIcon(R.drawable.magnifying_glass__1_);

        parentLayout.addView(viewPager2);
        parentLayout.addView(bottomNavigationView);
    }

    public class BottomAdapter extends FragmentStateAdapter {
        public BottomAdapter(@NonNull FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        @NonNull
        @Override
        public Fragment createFragment(int position) {
            if (position == 0){
                return new DataFragment();
            }
            if (position == 1){
                return new GraphFragment();
            }
            if (position == 2){
                return new SearchFragment();
            }
            return new DataFragment();
        }

        @Override
        public int getItemCount() {
            return 3;
        }
    }

}