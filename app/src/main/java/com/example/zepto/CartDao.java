package com.example.zepto;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface CartDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertOrUpdate(CartItem cartItem);

    @Update
    void updateCartItem(CartItem cartItem);

    @Delete
    void delete(CartItem cartItem);

    @Query("DELETE FROM cart_items WHERE productName = :productName")
    void deleteItem(String productName);

    @Query("SELECT * FROM cart_items WHERE productName= :name LIMIT 1")
    CartItem getItemByName(String name);

    @Query("DELETE FROM cart_items")
    void clearCart();

    @Query("SELECT * FROM cart_items")
    List<CartItem> getAllCartItems();
}
