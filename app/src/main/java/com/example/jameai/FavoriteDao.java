package com.example.jameai;
import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;
@Dao
public interface FavoriteDao {
    @Insert
    void insertFavorite(FavoriteTool favoriteTool);
    @Delete
    void deleteFavorite(FavoriteTool favoriteTool);
    @Query("DELETE FROM FavoriteTool WHERE toolId = :toolId AND userId = :userId")
    void removeFavorite(int toolId, int userId);
    @Query("SELECT Tool.* FROM Tool INNER JOIN FavoriteTool ON Tool.id = FavoriteTool.toolId WHERE FavoriteTool.userId = :userId")
            LiveData<List<Tool>> getUserFavoriteTools(int userId);
}