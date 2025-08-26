package com.example.zepto;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class ProductDetails extends AppCompatActivity {

    ImageView productImage;
    TextView productName, productPrice, productDescription, itemCount;
    Button addToCart, btnIncrease, btnDecrease;
    LinearLayout cartContainer;

    AppDatabase dbRoom;
    CartItem cartItem;
    int quantity = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_details);

        productImage = findViewById(R.id.detail_product_image);
        productName = findViewById(R.id.detail_product_name);
        productPrice = findViewById(R.id.detail_product_price);
        productDescription = findViewById(R.id.detail_product_description);
        addToCart = findViewById(R.id.detail_add_to_cart);
        cartContainer = findViewById(R.id.detail_cart_container);
        itemCount = findViewById(R.id.detail_item_count);
        btnIncrease = findViewById(R.id.detail_btn_increase);
        btnDecrease = findViewById(R.id.detail_btn_decrease);
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);

        dbRoom = Room.databaseBuilder(getApplicationContext(),
                        AppDatabase.class, "zepto_db")
                .allowMainThreadQueries()
                .fallbackToDestructiveMigration()
                .build();


        String name = getIntent().getStringExtra("name");
        String price = getIntent().getStringExtra("price");
        String imageUrl = getIntent().getStringExtra("imageUrl");
        String description = getIntent().getStringExtra("description");

        productName.setText(name);
        productPrice.setText("₹ "+price);
        productDescription.setText(description);

        if (imageUrl != null && imageUrl.startsWith("http")) {
            Glide.with(this).load(imageUrl).into(productImage);
        }

        cartItem = dbRoom.cartDao().getItemByName(name);
        if (cartItem != null) {
            quantity = cartItem.getQuantity();
            itemCount.setText(String.valueOf(quantity));
            addToCart.setVisibility(View.GONE);
            cartContainer.setVisibility(View.VISIBLE);
        }

        addToCart.setOnClickListener(v -> {
            cartItem = new CartItem(name, imageUrl, price, 1);
            dbRoom.cartDao().insertOrUpdate(cartItem);
            addToCart.setVisibility(View.GONE);
            cartContainer.setVisibility(View.VISIBLE);
            itemCount.setText("1");
            Toast.makeText(ProductDetails.this, "Added to Cart", Toast.LENGTH_SHORT).show();
        });

        btnIncrease.setOnClickListener(v -> {
            quantity++;
            cartItem.setQuantity(quantity);
            dbRoom.cartDao().insertOrUpdate(cartItem);
            itemCount.setText(String.valueOf(quantity));
        });

        btnDecrease.setOnClickListener(v -> {
            if (quantity > 1) {
                quantity--;
                cartItem.setQuantity(quantity);
                dbRoom.cartDao().insertOrUpdate(cartItem);
                itemCount.setText(String.valueOf(quantity));
            } else {
                dbRoom.cartDao().delete(cartItem);
                cartItem = null;
                addToCart.setVisibility(View.VISIBLE);
                cartContainer.setVisibility(View.GONE);
                Toast.makeText(ProductDetails.this, "Removed from Cart", Toast.LENGTH_SHORT).show();
            }
        });

        bottomNavigationView.setOnNavigationItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_back) {
                onBackPressed();
                return true;
            } else if (itemId == R.id.nav_zepto) {
                startActivity(new Intent(ProductDetails.this, ProductPage.class));
                return true;
            }
            else if (itemId == R.id.nav_category) {
                startActivity(new Intent(ProductDetails.this, CategoryActivity.class));
                return true;
            } else if (itemId == R.id.nav_apparel) {
                startActivity(new Intent(ProductDetails.this, Apparel.class));
                return true;
            } else if (itemId == R.id.nav_cart) {
                startActivity(new Intent(ProductDetails.this, CartActivity.class));
                return true;
            }
            return false;
        });
    }
}