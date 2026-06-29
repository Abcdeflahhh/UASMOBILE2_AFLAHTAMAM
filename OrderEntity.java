package com.example.padukamamskieee;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "order_table")
public class OrderEntity {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String orderDate;
    private long totalPrice;
    private String status;
    private String itemsSummary;

    public OrderEntity(String orderDate, long totalPrice, String status, String itemsSummary) {
        this.orderDate = orderDate;
        this.totalPrice = totalPrice;
        this.status = status;
        this.itemsSummary = itemsSummary;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getOrderDate() { return orderDate; }
    public long getTotalPrice() { return totalPrice; }
    public String getStatus() { return status; }
    public String getItemsSummary() { return itemsSummary; }
}