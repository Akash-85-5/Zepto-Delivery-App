package com.example.zepto;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface AddressDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(AddressDetais address);

    @Update
    void update(AddressDetais address);

    @Delete
    void delete(AddressDetais address);

    @Query("SELECT * FROM Address ORDER BY id DESC")
    List<AddressDetais> getAll();

    @Query("SELECT * FROM Address WHERE id = :id LIMIT 1")
    AddressDetais getById(int id);
}
