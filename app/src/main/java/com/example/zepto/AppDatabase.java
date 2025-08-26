package com.example.zepto;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {Product.class, CartItem.class, AddressDetais.class}, version = 4, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    public abstract ProductDao productDao();
    public abstract CartDao cartDao();

    public abstract AddressDao addressDao();
}
