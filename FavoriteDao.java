package com.example.padukamamskieee;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import java.util.List;

@Dao
public interface FavoriteDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(FavoriteItem item);

    @Delete
    void delete(FavoriteItem item);

    @Query("SELECT * FROM favorite_table")
    LiveData<List<FavoriteItem>> getAllFavorites();

    @Query("SELECT EXISTS (SELECT 1 FROM favorite_table WHERE name = :productName)")
    boolean isFavorite(String productName);

    @Query("DELETE FROM favorite_table WHERE name = :productName")
    void deleteByName(String productName);
}