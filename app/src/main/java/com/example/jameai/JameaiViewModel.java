package com.example.jameai;


import android.app.Application;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.lifecycle.MutableLiveData;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;


import java.util.List;


public class JameaiViewModel extends AndroidViewModel {

    public static final String ALL_FACULTIES = "All";

    private String selectedFaculty = ALL_FACULTIES;
    private boolean onlyAvailable = true;
    private JameaiRepository repository;
    private final MutableLiveData<UiState> authState = new MutableLiveData<>();
    private final MutableLiveData<Bitmap> idCardPhoto = new MutableLiveData<>();
    private final MutableLiveData<UiState> publishState = new MutableLiveData<>();

    public JameaiViewModel(@NonNull Application application) {
        super(application);
        repository = new JameaiRepository(application);
    }

    // --- Auth ---
    public LiveData<UiState> getAuthState() {
        return authState;
    }

    public void registerUser(User user, String password) {
        repository.registerUser(user, password, authState);
    }
    public void loginUser(String universityId, String password) {
        repository.loginUser(universityId, password, authState);
    }

    public void logoutUser() {
        repository.logoutUser();
    }

    public LiveData<User> getCurrentUser() {
        return repository.getCurrentUser();
    }

    public String getCurrentUid() {
        return repository.getCurrentUid();
    }
    public LiveData<Bitmap> getIdCardPhoto() {
        return idCardPhoto;
    }

    public void loadIdCardPhoto(Uri uri) {
        repository.loadPhoto(uri, idCardPhoto);
    }
        // --- User ---
    public void insertUser(User user) {
        repository.insertUser(user);
    }


    public void updateUser(User user) {
        repository.updateUser(user);
    }


    public void deleteUser(User user) {
        repository.deleteUser(user);
    }


    public LiveData<List<User>> getAllUsers() {
        return repository.getAllUsers();
    }


    public LiveData<User> getUserById(int userId) {
        return repository.getUserById(userId);
    }

    // --- Home list ---
    public LiveData<List<Tool>> getTools() {
        return repository.getTools(selectedFaculty, onlyAvailable);
    }

    public String getSelectedFaculty() {
        return selectedFaculty;
    }

    public void setSelectedFaculty(String faculty) {
        selectedFaculty = faculty;
    }

    public boolean isOnlyAvailable() {
        return onlyAvailable;
    }

    public void setOnlyAvailable(boolean onlyAvailable) {
        this.onlyAvailable = onlyAvailable;
    }


    // --- Tool ---
    public void insertTool(Tool tool) {
        repository.insertTool(tool);
    }

    public LiveData<UiState> getPublishState() {
        return publishState;
    }

    public void publishTool(Tool tool) {
        repository.publishTool(tool, publishState);
    }

    public void updateTool(Tool tool) {
        repository.updateTool(tool);
    }


    public void deleteTool(Tool tool) {
        repository.deleteTool(tool);
    }


    public LiveData<List<Tool>> getAllTools() {
        return repository.getAllTools();
    }


    public LiveData<List<Tool>> getToolsByCategory(String category) {
        return repository.getToolsByCategory(category);
    }


    public LiveData<List<Tool>> searchTools(String keyword) {
        return repository.searchTools(keyword);
    }


    public LiveData<Tool> getToolById(int toolId) {
        return repository.getToolById(toolId);
    }


    // --- Rental ---
    public void insertRental(Rental rental) {
        repository.insertRental(rental);
    }


    public void updateRental(Rental rental) {
        repository.updateRental(rental);
    }


    public void deleteRental(Rental rental) {
        repository.deleteRental(rental);
    }


    public void updateRentalStatus(int rentalId, String newStatus) {
        repository.updateRentalStatus(rentalId, newStatus);
    }


    public LiveData<List<Rental>> getRentalsByRenter(int renterId) {
        return repository.getRentalsByRenter(renterId);
    }


    public LiveData<List<Rental>> getIncomingRequests(int ownerId) {
        return repository.getIncomingRequests(ownerId);
    }


    // --- FavoriteTool ---
    public void insertFavorite(FavoriteTool favoriteTool) {
        repository.insertFavorite(favoriteTool);
    }


    public void deleteFavorite(FavoriteTool favoriteTool) {
        repository.deleteFavorite(favoriteTool);
    }


    public void removeFavorite(int toolId, int userId) {
        repository.removeFavorite(toolId, userId);
    }


    public LiveData<List<Tool>> getUserFavoriteTools(int userId) {
        return repository.getUserFavoriteTools(userId);
    }
}