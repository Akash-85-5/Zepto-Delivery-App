package com.example.zepto;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class CategoryActivity extends AppCompatActivity {

    private TextView searchBar;

    private RecyclerView CrecyclerView;

    private RecyclerView CrecyclerView1;
    private CategoryAdapter categoryAdapter,categoryAdapter2;
    private List<Category> categoryList;
    private List<Category> otherCategories;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);

        CrecyclerView = findViewById(R.id.Crecyclerview);
        CrecyclerView1 = findViewById(R.id.Crecyclerview1);
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);

        CrecyclerView.setLayoutManager(new GridLayoutManager(this, 3));
        CrecyclerView1.setLayoutManager(new GridLayoutManager(this, 3));


        categoryList = new ArrayList<>();
        categoryList.add(new Category("Fruits & Vegetables", R.drawable.fruit));
        categoryList.add(new Category("Dairy, Bread & Eggs", R.drawable.bread));
        categoryList.add(new Category("Atta, Rice, Oil & Dals", R.drawable.ata));
        categoryList.add(new Category("Masala & Dry Fruits", R.drawable.dryfruit));
        categoryList.add(new Category("Packaged Food", R.drawable.maggi));

        otherCategories = new ArrayList<>();
        otherCategories.add(new Category("Tea, Coffee & More", R.drawable.tea));
        otherCategories.add(new Category("Frozen Food", R.drawable.frozen));
        otherCategories.add(new Category("Ice creams & More", R.drawable.icecream));
        otherCategories.add(new Category("Snacks", R.drawable.snacks));

        categoryAdapter = new CategoryAdapter(this, categoryList);
        categoryAdapter2 = new CategoryAdapter(this, otherCategories);
        CrecyclerView.setAdapter(categoryAdapter);
        CrecyclerView1.setAdapter(categoryAdapter2);

        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();

                if (itemId == R.id.nav_back) {
                    onBackPressed();
                    return true;

                } else if(itemId == R.id.nav_zepto) {
                    Intent intent = new Intent(CategoryActivity.this, ProductPage.class);
                    startActivity(intent);
                    return true;
                }
                else if(itemId == R.id.nav_category) {
                    Intent intent = new Intent(CategoryActivity.this, CategoryActivity.class);
                    startActivity(intent);
                    return true;
                } else if (itemId == R.id.nav_apparel) {
                    Intent intent = new Intent(CategoryActivity.this, Apparel.class);
                    startActivity(intent);

                    return true;
                } else if (itemId == R.id.nav_cart) {
                    Intent intent = new Intent(CategoryActivity.this, CartActivity.class);
                    startActivity(intent);

                    return true;
                } else {
                    return false;
                }
            }
        });
    }
}
