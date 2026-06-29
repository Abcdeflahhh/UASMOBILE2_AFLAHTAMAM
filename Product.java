package com.example.padukamamskieee;

public class Product {
    private String name;
    private String price;
    private String rating;
    private int imageRes;
    private long priceLong;
    private int salesCount;
    private long timestamp; // Untuk filter terbaru

    public Product(String name, String price, String rating, int imageRes, long priceLong, int salesCount, long timestamp) {
        this.name = name;
        this.price = price;
        this.rating = rating;
        this.imageRes = imageRes;
        this.priceLong = priceLong;
        this.salesCount = salesCount;
        this.timestamp = timestamp;
    }

    public String getName() { return name; }
    public String getPrice() { return price; }
    public String getRating() { return rating; }
    public int getImageRes() { return imageRes; }
    public long getPriceLong() { return priceLong; }
    public int getSalesCount() { return salesCount; }
    public long getTimestamp() { return timestamp; }
}