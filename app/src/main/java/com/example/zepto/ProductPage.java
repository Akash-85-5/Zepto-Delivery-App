package com.example.zepto;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Room;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;

public class ProductPage extends AppCompatActivity {

    private EditText searchbar;
    private ImageView profileIcon;
    private RecyclerView recyclerview;
    private ProductAdapter productAdapter;
    private List<Product> productList = new ArrayList<>();
    private List<Product> filteredList = new ArrayList<>();

    private AppDatabase dbRoom;
    private FirebaseFirestore dbFirestore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_page);

        recyclerview = findViewById(R.id.Recyclerview);
        searchbar = findViewById(R.id.search_bar);
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);
        profileIcon = findViewById(R.id.profile);

        recyclerview.setLayoutManager(new GridLayoutManager(this, 3));


        dbRoom = Room.databaseBuilder(getApplicationContext(), AppDatabase.class, "zepto_db")
                .allowMainThreadQueries()
                .fallbackToDestructiveMigration()
                .build();
        dbFirestore = FirebaseFirestore.getInstance();


        productAdapter = new ProductAdapter(this, filteredList);
        recyclerview.setAdapter(productAdapter);


        loadProducts();


        searchbar.addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s,int start,int before,int count) {
                filterProducts(s.toString());
            }
            @Override public void beforeTextChanged(CharSequence s,int start,int count,int after){}
            @Override public void afterTextChanged(Editable s){}
        });


        bottomNavigationView.setOnNavigationItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_back) {
                onBackPressed();
                return true;
            } else if (itemId == R.id.nav_zepto) {
                startActivity(new Intent(ProductPage.this, ProductPage.class));
                return true;
            }
            else if (itemId == R.id.nav_category) {
                startActivity(new Intent(ProductPage.this, CategoryActivity.class));
                return true;
            } else if (itemId == R.id.nav_apparel) {
                startActivity(new Intent(ProductPage.this, Apparel.class));
                return true;
            } else if (itemId == R.id.nav_cart) {
                startActivity(new Intent(ProductPage.this, CartActivity.class));
                return true;
            }
            return false;
        });


        profileIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ProductPage.this, SettingsActivity.class);
                startActivity(intent);
            }
        });
    }

    private void loadProducts() {
        if (isOnline()) {
            dbFirestore.collection("Products")
                    .get()
                    .addOnSuccessListener(queryDocumentSnapshots -> {
                        List<Product> onlineProducts = new ArrayList<>();
                        for (DocumentSnapshot doc : queryDocumentSnapshots) {
                            Product product = doc.toObject(Product.class);
                            onlineProducts.add(product);
                        }
                        dbRoom.productDao().clearProducts();
                        dbRoom.productDao().insertProducts(onlineProducts);
                        updateRecyclerView(onlineProducts);
                    });
        } else {

            List<Product> offlineProducts = dbRoom.productDao().getAllProducts();
            updateRecyclerView(offlineProducts);
        }
    }

    private void updateRecyclerView(List<Product> products) {
        productList.clear();
        productList.addAll(products);
        filteredList.clear();
        filteredList.addAll(products);
        productAdapter.notifyDataSetChanged();
    }

    private void filterProducts(String query) {
        filteredList.clear();
        if (query.isEmpty()) {
            filteredList.addAll(productList);
        } else {
            for (Product product : productList) {
                if (product.getName().toLowerCase().contains(query.toLowerCase())) {
                    filteredList.add(product);
                }
            }
        }
        productAdapter.notifyDataSetChanged();
    }

    private boolean isOnline() {
        ConnectivityManager cm = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        return cm.getActiveNetworkInfo() != null && cm.getActiveNetworkInfo().isConnected();
    }
}
