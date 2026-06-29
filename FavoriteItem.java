package com.example.padukamamskieee;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "favorite_table")
public class FavoriteItem {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String name;
    private String price;
    private String rating;
    private int imageRes;
    private long priceLong;
    private int salesCount;
    private long timestamp;

    public FavoriteItem(String name, String price, String rating, int imageRes, long priceLong, int salesCount, long timestamp) {
        this.name = name;
        this.price = price;
        this.rating = rating;
        this.imageRes = imageRes;
        this.priceLong = priceLong;
        this.salesCount = salesCount;
        this.timestamp = timestamp;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public String getPrice() { return price; }
    public String getRating() { return rating; }
    public int getImageRes() { return imageRes; }
    public long getPriceLong() { return priceLong; }
    public int getSalesCount() { return salesCount; }
    public long getTimestamp() { return timestamp; }
}