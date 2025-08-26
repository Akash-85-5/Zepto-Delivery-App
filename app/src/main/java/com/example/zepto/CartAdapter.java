package com.example.zepto;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Room;

import com.bumptech.glide.Glide;

import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.CartViewHolder> {

    private Context cContext;
    private List<CartItem> cProductList;

    public CartAdapter(Context context, List<CartItem> CartList){
        this.cContext = context;
        this.cProductList = CartList;
    }

    @NonNull
    @Override
    public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(cContext).inflate(R.layout.cart_item,parent,false);
        return new CartViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CartViewHolder holder, int position) {
        CartItem cartItem = cProductList.get(position);
        if (cartItem.getImageUrl() != null && cartItem.getImageUrl().startsWith("http")) {
            Glide.with(cContext)
                    .load(cartItem.getImageUrl())
                    .into(holder.imageView);
        }
        holder.quantity.setText(String.valueOf(cartItem.getQuantity()));
        holder.CproductName.setText(cartItem.getProductName());

        double actualPrice = Integer.parseInt(cartItem.getPrice());
        double totalPrice = actualPrice * cartItem.getQuantity();
        holder.price.setText(String.valueOf(totalPrice));

        holder.remove.setOnClickListener(v ->{
            if (!isOnline(cContext)) {
                Toast.makeText(cContext, "You're offline. You can't remove products.", Toast.LENGTH_SHORT).show();
                return;
            }
            AppDatabase dbRoom = Room.databaseBuilder(cContext,
                            AppDatabase.class, "zepto_db")
                    .allowMainThreadQueries()
                    .fallbackToDestructiveMigration()
                    .build();
            dbRoom.cartDao().deleteItem(cartItem.getProductName());
            cProductList.remove(position);
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, cProductList.size());
        });
    }

    @Override
    public int getItemCount() {
        return cProductList.size();
    }

    public class CartViewHolder extends RecyclerView.ViewHolder{
        ImageView imageView;
        TextView CproductName, quantity, price;
        Button remove;

        public CartViewHolder(@NonNull View itemView){
            super(itemView);

            imageView = itemView.findViewById(R.id.cart_product_image);
            CproductName = itemView.findViewById(R.id.cart_product_name);
            quantity = itemView.findViewById(R.id.cart_product_quantity);
            price = itemView.findViewById(R.id.cart_product_price);
            remove = itemView.findViewById(R.id.remove_from_cart);
        }
    }

    public boolean isOnline(Context context) {
        ConnectivityManager cm = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        if (cm != null) {
            NetworkInfo ni = cm.getActiveNetworkInfo();
            return ni != null && ni.isConnected();
        }
        return false;
    }
}
