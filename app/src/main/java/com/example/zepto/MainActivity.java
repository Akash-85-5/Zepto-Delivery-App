package com.example.zepto;

import androidx.appcompat.app.AppCompatActivity;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    public EditText phoneInput;

    public Button continueButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        createNotificationChannel();

        phoneInput = findViewById(R.id.phoneInput);
        continueButton = findViewById(R.id.continuebtn);

        TextView TermsText = findViewById(R.id.termstext);
        String fullText = "By clicking Continue, you agree to our \nTerms of use and privacy policy";
        SpannableString spannable = new SpannableString(fullText);

        TermsText.setText(spannable);

        continueButton.setOnClickListener(v -> {

            String phoneNumber = phoneInput.getText().toString().trim();

            if(TextUtils.isEmpty(phoneNumber)){
                Toast.makeText(MainActivity.this, "Please Enter a Phone Number", Toast.LENGTH_SHORT).show();
            } else if (phoneNumber.length() < 10) {
                Toast.makeText(MainActivity.this, "Phone number must be at least 10 digits", Toast.LENGTH_SHORT).show();
            }
            else {
                Toast.makeText(MainActivity.this, "Phone number entered: "+phoneNumber, Toast.LENGTH_SHORT).show();

                Intent intent  = new Intent(MainActivity.this,ProductPage.class);
                intent.putExtra("phone_number",phoneNumber);
                startActivity(intent);
            }
        });
    }
    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    "order_channel",
                    "Order Notifications",
                    NotificationManager.IMPORTANCE_HIGH
            );
            channel.setDescription("Notifications for order updates and offers");

            NotificationManager manager = getSystemService(NotificationManager.class);
            if (manager != null) {
                manager.createNotificationChannel(channel);
            }
        }
    }
}