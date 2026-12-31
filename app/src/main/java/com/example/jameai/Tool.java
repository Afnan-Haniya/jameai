package com.example.jameai;
import android.graphics.Bitmap;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;
@Entity(
        indices = {@Index("ownerId")},
        foreignKeys = @ForeignKey(
                entity = User.class,
                parentColumns = {"id"},
                childColumns = {"ownerId"},
                onDelete = ForeignKey.CASCADE
        )
)
@TypeConverters({JameaiConverter.class})
public class Tool {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private int ownerId;
    private String ownerName;
    private String universityName;
    private String isbnOrBarcode;
    private String title;
    private String category;
    private String faculty;
    private String condition;
    private String description;
    private double dailyPrice;
    private double weeklyPrice;
    private double semesterPrice;
    private double securityDeposit;
    private Bitmap photo;
    private double rating;
    private boolean isFeatured;
    private boolean isAvailable;

    public Tool(int id, int ownerId, String ownerName,
                String universityName, String isbnOrBarcode,
                String title, String category, String condition,
                String description, double dailyPrice, double weeklyPrice,
                double semesterPrice, double securityDeposit, Bitmap photo,
                double rating, boolean isFeatured, boolean isAvailable) {
        this.id = id;
        this.ownerId = ownerId;
        this.ownerName = ownerName;
        this.universityName = universityName;
        this.isbnOrBarcode = isbnOrBarcode;
        this.title = title;
        this.category = category;
        this.condition = condition;
        this.description = description;
        this.dailyPrice = dailyPrice;
        this.weeklyPrice = weeklyPrice;
        this.semesterPrice = semesterPrice;
        this.securityDeposit = securityDeposit;
        this.photo = photo;
        this.rating = rating;
        this.isFeatured = isFeatured;
        this.isAvailable = isAvailable;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(int ownerId) {
        this.ownerId = ownerId;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getUniversityName() {
        return universityName;
    }

    public void setUniversityName(String universityName) {
        this.universityName = universityName;
    }

    public String getIsbnOrBarcode() {
        return isbnOrBarcode;
    }

    public void setIsbnOrBarcode(String isbnOrBarcode) {
        this.isbnOrBarcode = isbnOrBarcode;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getFaculty() {
        return faculty;
    }

    public void setFaculty(String faculty) {
        this.faculty = faculty;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getDailyPrice() {
        return dailyPrice;
    }

    public void setDailyPrice(double dailyPrice) {
        this.dailyPrice = dailyPrice;
    }

    public double getWeeklyPrice() {
        return weeklyPrice;
    }

    public void setWeeklyPrice(double weeklyPrice) {
        this.weeklyPrice = weeklyPrice;
    }

    public double getSemesterPrice() {
        return semesterPrice;
    }

    public void setSemesterPrice(double semesterPrice) {
        this.semesterPrice = semesterPrice;
    }

    public double getSecurityDeposit() {
        return securityDeposit;
    }

    public void setSecurityDeposit(double securityDeposit) {
        this.securityDeposit = securityDeposit;
    }

    public Bitmap getPhoto() {
        return photo;
    }

    public void setPhoto(Bitmap photo) {
        this.photo = photo;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public boolean isFeatured() {
        return isFeatured;
    }

    public void setFeatured(boolean featured) {
        isFeatured = featured;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }
}
