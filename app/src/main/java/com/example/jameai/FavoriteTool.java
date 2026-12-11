package com.example.jameai;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.Index;
import androidx.room.PrimaryKey;
@Entity(
        indices = {@Index("toolId")},
        foreignKeys = @ForeignKey(
                entity = Tool.class,
                parentColumns = {"id"},
                childColumns = {"toolId"},
                onDelete = ForeignKey.CASCADE
        )
)
public class FavoriteTool {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private int toolId;
    private int userId;
    public FavoriteTool(int toolId, int userId) {
        this.toolId = toolId;
        this.userId = userId;
    }
    @Ignore
    public FavoriteTool(int id, int toolId, int userId) {
        this.id = id;
        this.toolId = toolId;
        this.userId = userId;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getToolId() { return toolId; }
    public void setToolId(int toolId) { this.toolId = toolId; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
}

