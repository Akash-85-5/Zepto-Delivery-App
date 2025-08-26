package com.example.zepto;

import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Room;

import com.bumptech.glide.Glide;

import java.util.List;


public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {
        private Context mContext;
        private List<Product> mProductList;

    public ProductAdapter(Context context, List<Product> ProductList){
        this.mContext = context;
        this.mProductList = ProductList;
    }

    @NonNull
    @Override

    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(mContext).inflate(R.layout.product_item, parent, false);
        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        Product product = mProductList.get(position);

        holder.tvProductName.setText(product.getName());
        holder.tvProductPrice.setText("₹ " + product.getPrice());
        holder.tvProductMrp.setText(product.getMrp());

        holder.tvProductMrp.setPaintFlags(holder.tvProductMrp.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        holder.tvQuantity.setText(product.getQuantity());

        if (product.getImageUrl() != null && product.getImageUrl().startsWith("http")) {
            Glide.with(mContext)
                    .load(product.getImageUrl())
                    .into(holder.imageView);
        }

        holder.btnIncrease.setOnClickListener(v -> {
            int count = Integer.parseInt(holder.tvItemCount.getText().toString());
            count++;
            holder.tvItemCount.setText(String.valueOf(count));
            AppDatabase dbRoom = Room.databaseBuilder(mContext,
                            AppDatabase.class, "zepto_db")
                    .allowMainThreadQueries()
                    .fallbackToDestructiveMigration()
                    .build();

            dbRoom.cartDao().insertOrUpdate(
                    new CartItem(product.getName(), product.getImageUrl(), product.getPrice(), count)
            );
        });

        holder.btnDecrease.setOnClickListener(v -> {
            int count = Integer.parseInt(holder.tvItemCount.getText().toString());
            if (count > 1) {
                count--;
                holder.tvItemCount.setText(String.valueOf(count));
                AppDatabase dbRoom = Room.databaseBuilder(mContext,
                                AppDatabase.class, "zepto_db")
                        .allowMainThreadQueries()
                        .fallbackToDestructiveMigration()
                        .build();

                dbRoom.cartDao().insertOrUpdate(
                        new CartItem(product.getName(), product.getImageUrl(), product.getPrice(), count)
                );
            } else {
                AppDatabase dbRoom = Room.databaseBuilder(mContext,
                                AppDatabase.class, "zepto_db")
                        .allowMainThreadQueries()
                        .fallbackToDestructiveMigration()
                        .build();
                dbRoom.cartDao().deleteItem(product.getName());
                holder.btnAddToCart.setVisibility(View.VISIBLE);
                holder.cartContainer.setVisibility(View.GONE);
            }
        });

        holder.btnAddToCart.setOnClickListener(v -> {
            if (!isOnline(mContext)) {
                Toast.makeText(mContext, "You're offline. You can't add products.", Toast.LENGTH_SHORT).show();
                return;
            }
            int quantity = Integer.parseInt(holder.tvItemCount.getText().toString());
            AppDatabase dbRoom = Room.databaseBuilder(mContext,
                            AppDatabase.class, "zepto_db")
                    .allowMainThreadQueries()
                    .fallbackToDestructiveMigration()
                    .build();

            dbRoom.cartDao().insertOrUpdate(
                    new CartItem(product.getName(), product.getImageUrl(), product.getPrice(), quantity)
            );
            holder.btnAddToCart.setVisibility(View.GONE);
            holder.cartContainer.setVisibility(View.VISIBLE);
        });

        holder.itemView.setOnClickListener(v -> {

            if (!isOnline(mContext)) {
                Toast.makeText(mContext, "You're offline. You can't Load.", Toast.LENGTH_SHORT).show();
                return;
            }
            Intent intent = new Intent(mContext, ProductDetails.class);
            intent.putExtra("name", product.getName());
            intent.putExtra("price", product.getPrice());
            intent.putExtra("imageUrl", product.getImageUrl());
            intent.putExtra("description", product.getDescription());
            mContext.startActivity(intent);
        });

    }

    @Override
    public int getItemCount(){return mProductList.size();}

    public class ProductViewHolder extends RecyclerView.ViewHolder{
        TextView tvProductName, tvProductPrice, tvProductMrp, tvQuantity, tvItemCount;
        ImageView imageView;
        Button btnAddToCart, btnIncrease, btnDecrease;
        LinearLayout cartContainer;

        public ProductViewHolder(@NonNull View itemView){
            super(itemView);

            tvProductName = itemView.findViewById(R.id.product_name);
            tvProductPrice = itemView.findViewById(R.id.product_price);
            tvProductMrp = itemView.findViewById(R.id.product_mrp);
            tvQuantity = itemView.findViewById(R.id.quantity);
            imageView = itemView.findViewById(R.id.product_image);
            btnAddToCart = itemView.findViewById(R.id.add_to_cart);
            btnIncrease = itemView.findViewById(R.id.btn_increase);
            btnDecrease = itemView.findViewById(R.id.btn_decrease);
            tvItemCount = itemView.findViewById(R.id.item_count);
            cartContainer = itemView.findViewById(R.id.cart_container);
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
