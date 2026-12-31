package com.example.jameai;
import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;
@Dao
public interface ToolDao {
    @Insert
    void insertTool(Tool tool);
    @Update
    void updateTool(Tool tool);
    @Delete
    void deleteTool(Tool tool);
    @Query("SELECT * FROM Tool ORDER BY isFeatured DESC, id DESC")
    LiveData<List<Tool>> getAllTools();
    @Query("SELECT * FROM Tool WHERE category = :category ORDER BY isFeatured DESC, id DESC")
            LiveData<List<Tool>> getToolsByCategory(String category);
    @Query("SELECT * FROM Tool WHERE title LIKE '%' || :keyword || '%' OR category LIKE '%' || :keyword || '%'")
            LiveData<List<Tool>> searchTools(String keyword);
    @Query("SELECT * FROM Tool WHERE id = :toolId")
    LiveData<Tool> getToolById(int toolId);

    // faculty = "All" returns every faculty. onlyAvailable = false also returns rented tools.
    @Query("SELECT * FROM Tool WHERE (:faculty = 'All' OR faculty = :faculty) "
            + "AND (:onlyAvailable = 0 OR isAvailable = 1) "
            + "ORDER BY isFeatured DESC, id DESC")
    LiveData<List<Tool>> getTools(String faculty, boolean onlyAvailable);
}
