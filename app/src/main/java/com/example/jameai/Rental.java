package com.example.jameai;
import android.graphics.Bitmap;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;
import java.util.Date;
@Entity(
        indices = {@Index("toolId")},
        foreignKeys = @ForeignKey(
                entity = Tool.class,
                parentColumns = {"id"},
                childColumns = {"toolId"},
                onDelete = ForeignKey.CASCADE
        )
)
@TypeConverters({JameaiConverter.class})
public class Rental {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String contractCode;
    private int toolId;
    private String toolTitle;
    private int renterId;
    private String renterName;
    private int ownerId;
    private String durationType;
    private int durationCount;
    private Date startDate;
    private Date returnDate;
    private double rentalCost;
    private double securityDeposit;
    private double totalAmount;
    private String meetupPoint;
    private Bitmap handoverPhoto;
    private String status;
    private boolean reminderActive;

    public Rental(int id, String contractCode, int toolId, String toolTitle,
                  int renterId, String renterName, int ownerId, String durationType,
                  int durationCount, Date startDate, Date returnDate, double rentalCost,
                  double securityDeposit, double totalAmount, String meetupPoint,
                  Bitmap handoverPhoto, String status, boolean reminderActive) {
        this.id = id;
        this.contractCode = contractCode;
        this.toolId = toolId;
        this.toolTitle = toolTitle;
        this.renterId = renterId;
        this.renterName = renterName;
        this.ownerId = ownerId;
        this.durationType = durationType;
        this.durationCount = durationCount;
        this.startDate = startDate;
        this.returnDate = returnDate;
        this.rentalCost = rentalCost;
        this.securityDeposit = securityDeposit;
        this.totalAmount = totalAmount;
        this.meetupPoint = meetupPoint;
        this.handoverPhoto = handoverPhoto;
        this.status = status;
        this.reminderActive = reminderActive;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getContractCode() {
        return contractCode;
    }

    public void setContractCode(String contractCode) {
        this.contractCode = contractCode;
    }

    public int getToolId() {
        return toolId;
    }

    public void setToolId(int toolId) {
        this.toolId = toolId;
    }

    public String getToolTitle() {
        return toolTitle;
    }

    public void setToolTitle(String toolTitle) {
        this.toolTitle = toolTitle;
    }

    public int getRenterId() {
        return renterId;
    }

    public void setRenterId(int renterId) {
        this.renterId = renterId;
    }

    public String getRenterName() {
        return renterName;
    }

    public void setRenterName(String renterName) {
        this.renterName = renterName;
    }

    public int getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(int ownerId) {
        this.ownerId = ownerId;
    }

    public String getDurationType() {
        return durationType;
    }

    public void setDurationType(String durationType) {
        this.durationType = durationType;
    }

    public int getDurationCount() {
        return durationCount;
    }

    public void setDurationCount(int durationCount) {
        this.durationCount = durationCount;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }

    public double getRentalCost() {
        return rentalCost;
    }

    public void setRentalCost(double rentalCost) {
        this.rentalCost = rentalCost;
    }

    public double getSecurityDeposit() {
        return securityDeposit;
    }

    public void setSecurityDeposit(double securityDeposit) {
        this.securityDeposit = securityDeposit;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getMeetupPoint() {
        return meetupPoint;
    }

    public void setMeetupPoint(String meetupPoint) {
        this.meetupPoint = meetupPoint;
    }

    public Bitmap getHandoverPhoto() {
        return handoverPhoto;
    }

    public void setHandoverPhoto(Bitmap handoverPhoto) {
        this.handoverPhoto = handoverPhoto;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isReminderActive() {
        return reminderActive;
    }

    public void setReminderActive(boolean reminderActive) {
        this.reminderActive = reminderActive;
    }
}