package com.example.zepto;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;

public class SettingsActivity extends AppCompatActivity {

    private LinearLayout settings_order, settings_order_1, settings_Address;
    private ImageView backArrow;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        settings_order = findViewById(R.id.Settings_order_LL);
        settings_order_1 = findViewById(R.id.Setting_order_LL_1);
        settings_Address = findViewById(R.id.SettingsAddress);
        backArrow = findViewById(R.id.settings_back_arrow);
        backArrow.setOnClickListener(v -> {
            onBackPressed();
        });

        settings_order.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(SettingsActivity.this,MyOrderActivity.class);
                startActivity(intent);
            }
        });
        settings_order_1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(SettingsActivity.this,MyOrderActivity.class);
                startActivity(intent);
            }
        });

        settings_Address.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(SettingsActivity.this,Address.class);
                startActivity(intent);
            }
        });
    }
}