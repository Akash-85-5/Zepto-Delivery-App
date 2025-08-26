package com.example.zepto;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

public class AddressForm extends AppCompatActivity {

    private EditText edtName, edtPhone, edtAddress, edtCity, edtState, edtPincode;
    private Button btnSave;

    private AddressDao dao;
    private ImageView backArrow;
    private int editId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_address_form);


        backArrow = findViewById(R.id.addAddress_back_arrow);
        backArrow.setOnClickListener(v -> {
            onBackPressed();
        });

        AppDatabase dbRoom = Room.databaseBuilder(getApplicationContext(),
                        AppDatabase.class, "zepto_db")
                .allowMainThreadQueries()
                .fallbackToDestructiveMigration()
                .build();

        dao = dbRoom.addressDao();

        edtName = findViewById(R.id.FullName);
        edtPhone = findViewById(R.id.PhoneNumber);
        edtAddress = findViewById(R.id.HouseNo);
        edtCity = findViewById(R.id.City);
        edtState = findViewById(R.id.State);
        edtPincode = findViewById(R.id.Pincode);
        btnSave = findViewById(R.id.btnSaveAddress);

        if (getIntent().hasExtra("id")) {
            editId = getIntent().getIntExtra("id", -1);
            AddressDetais a = dao.getById(editId);
            if (a != null) {
                edtName.setText(a.getFullName());
                edtPhone.setText(a.getPhoneNumber());
                edtAddress.setText(a.getAddress());
                edtCity.setText(a.getCity());
                edtState.setText(a.getState());
                edtPincode.setText(a.getPincode());
            }
        }



        btnSave.setOnClickListener(v -> {

            String name = edtName.getText().toString().trim();
            String phone = edtPhone.getText().toString().trim();
            String address = edtAddress.getText().toString().trim();
            String city = edtCity.getText().toString().trim();
            String state = edtState.getText().toString().trim();
            String pincode = edtPincode.getText().toString().trim();

            if (TextUtils.isEmpty(name) || TextUtils.isEmpty(phone) ||
                    TextUtils.isEmpty(address) || TextUtils.isEmpty(city) ||
                    TextUtils.isEmpty(state) || TextUtils.isEmpty(pincode)) {

                Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!phone.matches("^[0-9]{10}$")) {
                Toast.makeText(this, "Enter a valid 10-digit phone number", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!pincode.matches("^[0-9]{6}$")) {
                Toast.makeText(this, "Enter a valid 6-digit pincode", Toast.LENGTH_SHORT).show();
                return;
            }

            AddressDetais a = new AddressDetais(
                    edtName.getText().toString(),
                    edtPhone.getText().toString(),
                    edtAddress.getText().toString(),
                    edtCity.getText().toString(),
                    edtState.getText().toString(),
                    edtPincode.getText().toString()
            );
            if (editId != -1) {
                a.setId(editId);
                dao.update(a);
            } else {
                dao.insert(a);
            }
            finish();
        });

    }
}