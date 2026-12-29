package com.example.jameai;
import android.graphics.Bitmap;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;
@Entity
@TypeConverters({JameaiConverter.class})
public class User {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String firebaseUid;
    private String fullName;
    private String universityIdNumber;
    private String universityName;
    private String faculty;
    private Bitmap idCardPhoto;
    private boolean isVerified;
    private double rating;
    private int reviewsCount;
    private double totalEarnings;
    private double netBalance;

    public User(String fullName, String universityIdNumber, String universityName,
                String faculty, Bitmap idCardPhoto, boolean isVerified, double rating,
                int reviewsCount, double totalEarnings, double netBalance) {
        this.fullName = fullName;
        this.universityIdNumber = universityIdNumber;
        this.universityName = universityName;
        this.faculty = faculty;
        this.idCardPhoto = idCardPhoto;
        this.isVerified = isVerified;
        this.rating = rating;
        this.reviewsCount = reviewsCount;
        this.totalEarnings = totalEarnings;
        this.netBalance = netBalance;
    }

    @Ignore
    public User(int id, String fullName, String universityIdNumber, String
            universityName,

                String faculty, Bitmap idCardPhoto, boolean isVerified, double rating,
                int reviewsCount, double totalEarnings, double netBalance) {
        this.id = id;
        this.fullName = fullName;
        this.universityIdNumber = universityIdNumber;
        this.universityName = universityName;
        this.faculty = faculty;
        this.idCardPhoto = idCardPhoto;
        this.isVerified = isVerified;
        this.rating = rating;
        this.reviewsCount = reviewsCount;
        this.totalEarnings=totalEarnings;
        this.netBalance=netBalance;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    public String getFirebaseUid() {
        return firebaseUid;
    }

    public void setFirebaseUid(String firebaseUid) {
        this.firebaseUid = firebaseUid;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getUniversityIdNumber() {
        return universityIdNumber;
    }

    public void setUniversityIdNumber(String universityIdNumber) {
        this.universityIdNumber = universityIdNumber;
    }

    public String getUniversityName() {
        return universityName;
    }

    public void setUniversityName(String universityName) {
        this.universityName = universityName;
    }

    public String getFaculty() {
        return faculty;
    }

    public void setFaculty(String faculty) {
        this.faculty = faculty;
    }

    public Bitmap getIdCardPhoto() {
        return idCardPhoto;
    }

    public void setIdCardPhoto(Bitmap idCardPhoto) {
        this.idCardPhoto = idCardPhoto;
    }

    public boolean isVerified() {
        return isVerified;
    }

    public void setVerified(boolean verified) {
        isVerified = verified;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public int getReviewsCount() {
        return reviewsCount;
    }

    public void setReviewsCount(int reviewsCount) {
        this.reviewsCount = reviewsCount;
    }

    public double getTotalEarnings() {
        return totalEarnings;
    }

    public void setTotalEarnings(double totalEarnings) {
        this.totalEarnings = totalEarnings;
    }

    public double getNetBalance() {
        return netBalance;
    }

    public void setNetBalance(double netBalance) {
        this.netBalance = netBalance;
    }
}
