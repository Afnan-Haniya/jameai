package com.example.jameai;
import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
@Database(
        entities = {User.class, Tool.class, Rental.class, FavoriteTool.class},
        version = 1,
        exportSchema = false
)
public abstract class JameaiDatabase extends RoomDatabase {
    public abstract UserDao userDao();
    public abstract ToolDao toolDao();
    public abstract RentalDao rentalDao();
    public abstract FavoriteDao favoriteDao();
    private static volatile JameaiDatabase INSTANCE;
    private static final int NUMBER_OF_THREADS = 4;
    static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);
    static JameaiDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (JameaiDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    JameaiDatabase.class, "jameai_database")
                            .fallbackToDestructiveMigration()
                            .build();

                }
            }
        }
        return INSTANCE;
    }
}
