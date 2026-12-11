package com.example.jameai;
import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;
@Dao
public interface RentalDao {
    @Insert
    void insertRental(Rental rental);
    @Update
    void updateRental(Rental rental);
    @Delete
    void deleteRental(Rental rental);
    @Query("SELECT * FROM Rental WHERE renterId = :renterId ORDER BY id DESC")
    LiveData<List<Rental>> getRentalsByRenter(int renterId);
    @Query("SELECT * FROM Rental WHERE ownerId = :ownerId AND status = 'Pending' ORDER BY id DESC")
            LiveData<List<Rental>> getIncomingRequests(int ownerId);
    @Query("UPDATE Rental SET status = :newStatus WHERE id = :rentalId")
    void updateRentalStatus(int rentalId, String newStatus);
}
