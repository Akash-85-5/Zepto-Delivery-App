package com.example.zepto;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class Apparel extends AppCompatActivity {

    private RecyclerView ArecyclerView;
    private CategoryAdapter categoryAdapter;
    private List<Category> categoryList;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_apparel);

        ArecyclerView =findViewById(R.id.Arecyclerview);
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);

        ArecyclerView.setLayoutManager(new GridLayoutManager(this, 4));

        categoryList = new ArrayList<>();
        categoryList.add(new Category("Men's Topwear", R.drawable.men_top));
        categoryList.add(new Category("Men's Bottomwear", R.drawable.mens_bottom));
        categoryList.add(new Category("Women's Topwear", R.drawable.women_top));
        categoryList.add(new Category("Women's Bottomwear", R.drawable.women_bottom));
        categoryList.add(new Category("Footwear", R.drawable.footwear));
        categoryList.add(new Category("Bags", R.drawable.bags));
        categoryList.add(new Category("Jewellery", R.drawable.jewellery));
        categoryList.add(new Category("Travel", R.drawable.travel));

        categoryAdapter = new CategoryAdapter(this, categoryList);

        ArecyclerView.setAdapter(categoryAdapter);


        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();

                if (itemId == R.id.nav_back) {
                    onBackPressed();
                    return true;

                } else if(itemId == R.id.nav_zepto) {
                    Intent intent = new Intent(Apparel.this, ProductPage.class);
                    startActivity(intent);
                    return true;
                }
                else if(itemId == R.id.nav_category) {
                    Intent intent = new Intent(Apparel.this, CategoryActivity.class);
                    startActivity(intent);
                    return true;
                } else if (itemId == R.id.nav_apparel) {
                    Intent intent = new Intent(Apparel.this, Apparel.class);
                    startActivity(intent);

                    return true;
                } else if (itemId == R.id.nav_cart) {
                    Intent intent = new Intent(Apparel.this, CartActivity.class);
                    startActivity(intent);

                    return true;
                } else {
                    return false;
                }
            }
        });
    }
}


