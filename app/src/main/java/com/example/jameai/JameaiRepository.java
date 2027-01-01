package com.example.jameai;


import android.app.Application;


import androidx.lifecycle.LiveData;


import java.util.List;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseNetworkException;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.FirebaseAuthInvalidUserException;
import com.google.firebase.auth.FirebaseAuthUserCollisionException;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.Map;
import com.google.firebase.firestore.DocumentSnapshot;

public class JameaiRepository {

    private static final String USERS = "users";
    private static final int MAX_PHOTO_SIZE = 800;

    private Application application;
    private FirebaseAuth firebaseAuth;
    private FirebaseFirestore firestore;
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
        this.application = application;
        firebaseAuth = FirebaseAuth.getInstance();
        firestore = FirebaseFirestore.getInstance();
    }
    // --- Auth: Firebase Authentication + Cloud Firestore + Room ---
    public void registerUser(final User user, String password, final MutableLiveData<UiState> result) {
        result.setValue(UiState.loading());
        if (!NetworkUtils.isOnline(application)) {
            result.setValue(UiState.error(NetworkUtils.OFFLINE_MESSAGE));
            return;
        }
        String email = AuthValidator.toEmail(user.getUniversityIdNumber());
        firebaseAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        FirebaseUser firebaseUser = firebaseAuth.getCurrentUser();
                        if (task.isSuccessful() && firebaseUser != null) {
                            user.setFirebaseUid(firebaseUser.getUid());
                            saveNewProfile(firebaseUser, user, result);
                        } else {
                            result.setValue(UiState.error(authErrorMessage(task.getException())));
                        }
                    }
                });
    }

    private void saveNewProfile(final FirebaseUser firebaseUser, final User user,
                                final MutableLiveData<UiState> result) {
        Map<String, Object> profile = new HashMap<>();
        profile.put("fullName", user.getFullName());
        profile.put("universityIdNumber", user.getUniversityIdNumber());
        profile.put("universityName", user.getUniversityName());
        profile.put("faculty", user.getFaculty());
        profile.put("isVerified", false);
        firestore.collection(USERS).document(firebaseUser.getUid()).set(profile)
                .addOnCompleteListener(new OnCompleteListener<Void>() {
                    @Override
                    public void onComplete(@NonNull Task<Void> task) {
                        if (task.isSuccessful()) {
                            cacheUser(user, result);
                        } else {
                            // Remove the half-created account so the student can try again
                            firebaseUser.delete();
                            result.setValue(UiState.error("Could not save your profile. Please try again."));
                        }
                    }
                });
    }
    public void loginUser(String universityId, String password, final MutableLiveData<UiState> result) {
        result.setValue(UiState.loading());
        if (!NetworkUtils.isOnline(application)) {
            result.setValue(UiState.error(NetworkUtils.OFFLINE_MESSAGE));
            return;
        }
        String email = AuthValidator.toEmail(universityId);
        firebaseAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        FirebaseUser firebaseUser = firebaseAuth.getCurrentUser();
                        if (task.isSuccessful() && firebaseUser != null) {
                            loadProfile(firebaseUser.getUid(), result);
                        } else {
                            result.setValue(UiState.error(authErrorMessage(task.getException())));
                        }
                    }
                });
    }

    private void loadProfile(final String uid, final MutableLiveData<UiState> result) {
        firestore.collection(USERS).document(uid).get()
                .addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                        if (!task.isSuccessful() || !task.getResult().exists()) {
                            firebaseAuth.signOut();
                            result.setValue(UiState.error("Could not load your profile. Please try again."));
                            return;
                        }
                        DocumentSnapshot profile = task.getResult();
                        User user = new User(
                                profile.getString("fullName"),
                                profile.getString("universityIdNumber"),
                                profile.getString("universityName"),
                                profile.getString("faculty"),
                                null,
                                Boolean.TRUE.equals(profile.getBoolean("isVerified")),
                                0, 0, 0, 0);
                        user.setFirebaseUid(uid);
                        cacheUser(user, result);
                    }
                });
    }

    public void logoutUser() {
        firebaseAuth.signOut();
    }

    /** Profile of the signed-in student, read from Room so it also works offline. */
    public LiveData<User> getCurrentUser() {
        return userDao.getUserByUid(getCurrentUid());
    }

    public String getCurrentUid() {
        FirebaseUser firebaseUser = firebaseAuth.getCurrentUser();
        if (firebaseUser == null) {
            return "";
        }
        return firebaseUser.getUid();
    }
    private void cacheUser(final User user, final MutableLiveData<UiState> result) {
        JameaiDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                User cached = userDao.getUserByUidSync(user.getFirebaseUid());
                if (cached == null) {
                    userDao.insertUser(user);
                } else {
                    user.setId(cached.getId());
                    if (user.getIdCardPhoto() == null) {
                        user.setIdCardPhoto(cached.getIdCardPhoto());
                    }
                    userDao.updateUser(user);
                }
                result.postValue(UiState.success("Welcome, " + user.getFullName()));
            }
        });
    }

    private String authErrorMessage(Exception error) {
        if (error instanceof FirebaseAuthUserCollisionException) {
            return "This university ID is already registered. Use the Login tab.";
        }
        if (error instanceof FirebaseAuthInvalidCredentialsException
                || error instanceof FirebaseAuthInvalidUserException) {
            return "Wrong university ID or password.";
        }
        if (error instanceof FirebaseNetworkException) {
            return NetworkUtils.OFFLINE_MESSAGE;
        }
        return "Something went wrong. Please try again.";
    }

    public void loadPhoto(final Uri uri, final MutableLiveData<Bitmap> result) {
        JameaiDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                result.postValue(ImageUtils.decodeSmall(
                        application.getContentResolver(), uri, MAX_PHOTO_SIZE));
            }
        });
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

    /** Saves a new tool in Room under the signed-in student. */
    public void publishTool(final Tool tool, final MutableLiveData<UiState> result) {
        final String uid = getCurrentUid();
        JameaiDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                User owner = userDao.getUserByUidSync(uid);
                if (owner == null) {
                    result.postValue(UiState.error("Please log out and log in again."));
                    return;
                }
                tool.setOwnerId(owner.getId());
                tool.setOwnerName(owner.getFullName());
                tool.setUniversityName(owner.getUniversityName());
                toolDao.insertTool(tool);
                result.postValue(UiState.success("Tool published"));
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


    public LiveData<List<Tool>> getTools(String faculty, boolean onlyAvailable) {
        return toolDao.getTools(faculty, onlyAvailable);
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