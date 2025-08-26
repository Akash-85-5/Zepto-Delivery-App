package com.example.zepto;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.ImageView;

import java.util.ArrayList;
import java.util.List;

public class MyOrderActivity extends AppCompatActivity {

    //private ImageView OrderProductImage;
    private RecyclerView Orecyclerview;
    private OrderAdapter orderAdapter;
    private ImageView backArrow;
    private List<Order> orderList;
    private List<Order> filteredList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_order);

        Orecyclerview = findViewById(R.id.Orecyclerview);
        backArrow = findViewById(R.id.order_back_arrow);
        backArrow.setOnClickListener(v -> {
            onBackPressed();
        });

    Orecyclerview.setLayoutManager(new GridLayoutManager(this,1));

    orderList = new ArrayList<>();
    orderList.add(new Order(R.drawable.maggi,"Maggi","OrderID = aejnjwnfirn","Expected Date = 5/07/2025","Mon 26 July, 2025","Wed 28 July, 2025","Tue 04 August, 2025"));
    orderList.add(new Order(R.drawable.amul_milk,"Amul Milk","Ordered on 28/06/2025","OrderID = aejnjwnfirn","Wed 28 July, 2025","Tue 04 August, 2025","Mon 26 July, 2025"));
    orderList.add(new Order(R.drawable.apple,"Apple","Ordered on 28/06/2025","OrderID = aejnjwnfirn","Tue 04 August, 2025","Mon 26 July, 2025","Fri 07 August, 2025"));
    orderList.add(new Order(R.drawable.men_top,"Shirt","Ordered on 28/06/2025","OrderID = aejnjwnfirn","Expected Date = 5/07/2025","Mon 26 July, 2025","Wed 28 July, 2025"));
    orderList.add(new Order(R.drawable.bags,"Bag","Ordered on 28/06/2025","OrderID = aejnjwnfirn","Wed 28 July, 2025","Wed 28 July, 2025","Thu 06 August, 2025"));

    filteredList = new ArrayList<>(orderList);
    orderAdapter = new OrderAdapter(this,filteredList);
    Orecyclerview.setAdapter(orderAdapter);
    }
}