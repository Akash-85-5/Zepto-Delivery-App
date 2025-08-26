package com.example.zepto;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Room;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;

public class CartActivity extends AppCompatActivity {

    private RecyclerView cartRecyclerview;
    private Button checkOut;
    private ImageView backArrow;
    private TextView totalPrice;
    private CartAdapter cartAdapter;
    private List<CartItem> cartItemList = new ArrayList<>();
    private static final int NOTIFICATION_REQUEST_CODE = 101;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        cartRecyclerview = findViewById(R.id.CartRecyclerview);
        checkOut = findViewById(R.id.btn_checkout);
        totalPrice = findViewById(R.id.total_price);
        backArrow = findViewById(R.id.cart_back_arrow);
        backArrow.setOnClickListener(v -> {
            onBackPressed();
        });

        cartRecyclerview.setLayoutManager(new GridLayoutManager(this, 1));

        AppDatabase dbRoom = Room.databaseBuilder(getApplicationContext(),
                        AppDatabase.class, "zepto_db")
                .allowMainThreadQueries()
                .fallbackToDestructiveMigration()
                .build();

        cartItemList = dbRoom.cartDao().getAllCartItems();

        cartAdapter = new CartAdapter(this, cartItemList);
        cartRecyclerview.setAdapter(cartAdapter);

        updateTotalPrice();

        checkOut.setOnClickListener(v -> {
            List<CartItem> cartItems = dbRoom.cartDao().getAllCartItems();

            if (cartItems == null || cartItems.isEmpty()) {
                Toast.makeText(this, "Your cart is empty. Add products to continue.", Toast.LENGTH_SHORT).show();
            } else {
                if (isOnline()) {

                    if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.POST_NOTIFICATIONS)
                            != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(this,
                                new String[]{android.Manifest.permission.POST_NOTIFICATIONS},
                                NOTIFICATION_REQUEST_CODE);
                        return;
                    }

                    NotificationCompat.Builder builder = new NotificationCompat.Builder(this, "order_channel")
                            .setSmallIcon(R.drawable.shopping_cart)
                            .setContentTitle("🛒 Order Update")
                            .setContentText("Your order will be placed after payment.")
                            .setPriority(NotificationCompat.PRIORITY_HIGH)
                            .setAutoCancel(true);

                    NotificationManagerCompat notificationManager = NotificationManagerCompat.from(this);
                    notificationManager.notify(1, builder.build());

                    Intent intent = new Intent(CartActivity.this, payment.class);
                    startActivity(intent);
                }
            }
        });
    }
    private void updateTotalPrice() {
        double total = 0;
        for (CartItem item : cartItemList) {
            total += Integer.parseInt(item.getPrice()) * item.getQuantity();
        }
        totalPrice.setText(String.valueOf("Total: "+total));
    }

    private boolean isOnline() {
        ConnectivityManager cm = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        return cm.getActiveNetworkInfo() != null && cm.getActiveNetworkInfo().isConnected();
    }
}