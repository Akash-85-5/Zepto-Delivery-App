package com.example.zepto;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AddressAdapter extends RecyclerView.Adapter<AddressAdapter.AddressViewHolder> {

    private Context aContext;
    private List<AddressDetais> addressList;
    private AddressDao dao;


    public AddressAdapter(Context aContext, List<AddressDetais> addressList, AddressDao dao) {
        this.aContext = aContext;
        this.addressList = addressList;
        this.dao = dao;

    }


    @NonNull
    @Override
    public AddressViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(aContext).inflate(R.layout.saved_address,parent,false);
        return new AddressViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AddressViewHolder holder, int position) {
        AddressDetais addressDetais = addressList.get(position);
        holder.fullname.setText(addressDetais.getFullName());
        holder.address.setText(addressDetais.getAddress()+","+
                addressDetais.getCity()+", "+
                addressDetais.getState()+", "+
                addressDetais.getPincode());
        holder.phonenumber.setText(addressDetais.getPhoneNumber());
        holder.edit.setOnClickListener(v -> {
            Intent intent = new Intent(aContext, AddressForm.class);
            intent.putExtra("id", addressDetais.getId());
            aContext.startActivity(intent);
        });
        holder.delete.setOnClickListener(v -> {
            dao.delete(addressDetais);
            addressList.remove(position);
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, addressList.size());
        });


    }

    @Override
    public int getItemCount() {
        return addressList.size();
    }

    public void setAddresses(List<AddressDetais> newAddresses) {
        this.addressList.clear();
        this.addressList.addAll(newAddresses);
        notifyDataSetChanged();
    }

    public class AddressViewHolder extends RecyclerView.ViewHolder{
        private TextView fullname, address, phonenumber;
        private Button edit, delete;

        private AddressViewHolder(@NonNull View itemView){
            super(itemView);
            fullname = itemView.findViewById(R.id.name);
            address = itemView.findViewById(R.id.fulladdress);
            phonenumber = itemView.findViewById(R.id.savePhn);
            edit = itemView.findViewById(R.id.edit);
            delete = itemView.findViewById(R.id.delete);

        }

    }
}
