package com.example.zepto;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.OrderViewHolder> {

    private Context context;
    private List<Order> orderList;

    public OrderAdapter(Context context, List<Order> orderList) {
        this.context = context;
        this.orderList = orderList;
    }

    @NonNull
    @Override
    public OrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.order_item, parent, false);
        return new OrderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrderViewHolder holder, int position) {
        Order order = orderList.get(position);

        holder.pName.setText(order.getpName());
        holder.imageResId.setImageResource(order.getImageResId());
        holder.orderId.setText(order.getOrderId());
        holder.orderStatus.setText(order.getOrderStatus());
        holder.expectedDate.setText(order.getExpectedDate());
        holder.shipStatus.setText(order.getShipStatus());
        holder.deliverStatus.setText(order.getDeliverStatus());

        holder.linearLayout_order.setOnClickListener(v -> {
            if (holder.linearLayout_order_1.getVisibility() == View.VISIBLE) {
                holder.linearLayout_order_1.setVisibility(View.GONE); // Hide
            } else {
                holder.linearLayout_order_1.setVisibility(View.VISIBLE); // Show
            }
        });


    }

    @Override
    public int getItemCount() {
        return orderList.size();
    }

    public class OrderViewHolder extends RecyclerView.ViewHolder {
        private ImageView imageResId;
        private LinearLayout linearLayout_order, linearLayout_order_1;
        private TextView orderStatus, orderId, expectedDate, pName, shipStatus, deliverStatus;
        private OrderViewHolder(@NonNull View itemView){
            super(itemView);
            imageResId = itemView.findViewById(R.id.order_product_image);
            orderId = itemView.findViewById(R.id.orderId);
            expectedDate = itemView.findViewById(R.id.expected_delivery);
            pName = itemView.findViewById(R.id.order_product_name);
            orderStatus = itemView.findViewById(R.id.orderStatus);
            shipStatus = itemView.findViewById(R.id.shipStatus);
            deliverStatus = itemView.findViewById(R.id.deliverStatus);
            linearLayout_order = itemView.findViewById(R.id.linearLayout_order);
            linearLayout_order_1 = itemView.findViewById(R.id.linearLayout_order_1);

        }
    }
}
