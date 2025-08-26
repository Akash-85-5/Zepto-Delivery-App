package com.example.zepto;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Room;

import java.util.ArrayList;
import java.util.List;

public class Address extends AppCompatActivity {

    private RecyclerView Arecyclerview;
    private AddressAdapter addressAdapter;
    private ImageView backArrow;
    private List<AddressDetais> addressDetaisList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_address);

        backArrow = findViewById(R.id.Address_back_arrow);
        backArrow.setOnClickListener(v -> {
            onBackPressed();
        });

        Arecyclerview = findViewById(R.id.AddressRecyclerview);
        Arecyclerview.setLayoutManager(new GridLayoutManager(this,1));

        AppDatabase dbRoom = Room.databaseBuilder(getApplicationContext(),
                        AppDatabase.class, "zepto_db")
                .allowMainThreadQueries()
                .fallbackToDestructiveMigration()
                .build();

        addressDetaisList = dbRoom.addressDao().getAll();

        addressAdapter = new AddressAdapter(this, addressDetaisList, dbRoom.addressDao());
        Arecyclerview.setAdapter(addressAdapter);


        TextView addNew = findViewById(R.id.btnAddAddress);
        addNew.setOnClickListener(v -> {
            Intent i = new Intent(Address.this, AddressForm.class);
            startActivity(i);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        AppDatabase dbRoom = Room.databaseBuilder(getApplicationContext(),
                        AppDatabase.class, "zepto_db")
                .allowMainThreadQueries()
                .fallbackToDestructiveMigration()
                .build();

        addressDetaisList = dbRoom.addressDao().getAll();
        addressAdapter.setAddresses(addressDetaisList);
    }
}
