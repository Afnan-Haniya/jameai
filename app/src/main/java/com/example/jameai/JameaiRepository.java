package com.example.jameai;


import android.app.Application;


import androidx.lifecycle.LiveData;


import java.util.List;


public class JameaiRepository {


    private UserDao userDao;
    private ToolDao toolDao;
    private RentalDao rentalDao;
    private FavoriteDao favoriteDao;


    public JameaiRepository(Application application) {
        JameaiDatabase db = JameaiDatabase.getDatabase(application);
        userDao = db.userDao();
        toolDao = db.toolDao();
        rentalDao = db.rentalDao();
        favoriteDao = db.favoriteDao();
    }


    // --- User ---
    public void insertUser(final User user) {
        JameaiDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                userDao.insertUser(user);
            }
        });
    }


    public void updateUser(final User user) {
        JameaiDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                userDao.updateUser(user);
            }
        });
    }


    public void deleteUser(final User user) {
        JameaiDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                userDao.deleteUser(user);
            }
        });
    }


    public LiveData<List<User>> getAllUsers() {
        return userDao.getAllUsers();
    }


    public LiveData<User> getUserById(int userId) {
        return userDao.getUserById(userId);
    }


    // --- Tool ---
    public void insertTool(final Tool tool) {
        JameaiDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                toolDao.insertTool(tool);
            }
        });
    }


    public void updateTool(final Tool tool) {
        JameaiDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                toolDao.updateTool(tool);
            }
        });
    }


    public void deleteTool(final Tool tool) {
        JameaiDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                toolDao.deleteTool(tool);
            }
        });
    }


    public LiveData<List<Tool>> getAllTools() {
        return toolDao.getAllTools();
    }


    public LiveData<List<Tool>> getToolsByCategory(String category) {
        return toolDao.getToolsByCategory(category);
    }


    public LiveData<List<Tool>> searchTools(String keyword) {
        return toolDao.searchTools(keyword);
    }


    public LiveData<Tool> getToolById(int toolId) {
        return toolDao.getToolById(toolId);
    }


    // --- Rental ---
    public void insertRental(final Rental rental) {
        JameaiDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                rentalDao.insertRental(rental);
            }
        });
    }


    public void updateRental(final Rental rental) {
        JameaiDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                rentalDao.updateRental(rental);
            }
        });
    }


    public void deleteRental(final Rental rental) {
        JameaiDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                rentalDao.deleteRental(rental);
            }
        });
    }


    public void updateRentalStatus(final int rentalId, final String newStatus) {
        JameaiDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                rentalDao.updateRentalStatus(rentalId, newStatus);
            }
        });
    }


    public LiveData<List<Rental>> getRentalsByRenter(int renterId) {
        return rentalDao.getRentalsByRenter(renterId);
    }


    public LiveData<List<Rental>> getIncomingRequests(int ownerId) {
        return rentalDao.getIncomingRequests(ownerId);
    }


    // --- FavoriteTool ---
    public void insertFavorite(final FavoriteTool favoriteTool) {
        JameaiDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                favoriteDao.insertFavorite(favoriteTool);
            }
        });
    }


    public void deleteFavorite(final FavoriteTool favoriteTool) {
        JameaiDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                favoriteDao.deleteFavorite(favoriteTool);
            }
        });
    }


    public void removeFavorite(final int toolId, final int userId) {
        JameaiDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                favoriteDao.removeFavorite(toolId, userId);
            }
        });
    }


    public LiveData<List<Tool>> getUserFavoriteTools(int userId) {
        return favoriteDao.getUserFavoriteTools(userId);
    }
}