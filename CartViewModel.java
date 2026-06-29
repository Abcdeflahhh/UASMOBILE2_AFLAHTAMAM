package com.example.padukamamskieee;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import java.util.List;

public class CartViewModel extends AndroidViewModel {
    private CartDao cartDao;
    private LiveData<List<CartItem>> allItems;

    public CartViewModel(Application application) {
        super(application);
        AppDatabase db = AppDatabase.getDatabase(application);
        cartDao = db.cartDao();
        allItems = cartDao.getAllCartItems();
    }

    public LiveData<List<CartItem>> getAllItems() { return allItems; }

    public void insert(CartItem item) {
        AppDatabase.databaseWriteExecutor.execute(() -> cartDao.insert(item));
    }

    public void update(CartItem item) {
        AppDatabase.databaseWriteExecutor.execute(() -> cartDao.update(item));
    }

    public void delete(CartItem item) {
        AppDatabase.databaseWriteExecutor.execute(() -> cartDao.delete(item));
    }
    
    public void deleteAll() {
        AppDatabase.databaseWriteExecutor.execute(() -> cartDao.deleteAll());
    }
}