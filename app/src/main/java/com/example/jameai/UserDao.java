package com.example.jameai;
import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;
@Dao
public interface UserDao {
    @Insert
    void insertUser(User user);
    @Update
    void updateUser(User user);
    @Delete
    void deleteUser(User user);
    @Query("SELECT * FROM User")
    LiveData<List<User>> getAllUsers();
    @Query("SELECT * FROM User WHERE id = :userId")
    LiveData<User> getUserById(int userId);
    @Query("SELECT * FROM User WHERE firebaseUid = :uid LIMIT 1")
    LiveData<User> getUserByUid(String uid);
    // Call only from a background thread
    @Query("SELECT * FROM User WHERE firebaseUid = :uid LIMIT 1")
    User getUserByUidSync(String uid);
}