package com.example.padukamamskieee;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
public interface OrderDao {
    @Insert
    void insert(OrderEntity order);

    @Delete
    void delete(OrderEntity order);

    @Query("SELECT * FROM order_table ORDER BY id DESC")
    LiveData<List<OrderEntity>> getAllOrders();

    @Query("DELETE FROM order_table")
    void deleteAllOrders();
}