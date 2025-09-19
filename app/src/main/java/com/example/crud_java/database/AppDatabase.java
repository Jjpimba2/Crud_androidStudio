package com.example.crud_java.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.crud_java.dao.NotaDao;
import com.example.crud_java.model.Nota;

// Avisa ao Room quais entidades ele vai usar e a versão do banco
@Database(entities = {Nota.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase INSTANCE;

    // DAO que o banco vai expor
    public abstract NotaDao notaDao();

    // Método singleton para acessar o banco
    public static synchronized AppDatabase getDatabase(Context context) {
        if (INSTANCE == null) {
            INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "notas_db"
                    )
                    .allowMainThreadQueries() // ⚠️ Apenas para teste! Melhor usar em background no futuro
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return INSTANCE;
    }
}