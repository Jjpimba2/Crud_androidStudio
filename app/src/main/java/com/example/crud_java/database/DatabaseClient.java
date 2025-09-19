package com.example.crud_java.database;

import android.content.Context;

import androidx.room.Room;

// Singleton: garante que só exista uma instância do banco
public class DatabaseClient {

    private static DatabaseClient instance;
    private final AppDatabase appDatabase;

    private DatabaseClient(Context context) {
        appDatabase = Room.databaseBuilder(context,
                        AppDatabase.class, "notas-db")
                .allowMainThreadQueries() // cuidado: só para testes
                .build();
    }

    public static synchronized DatabaseClient getInstance(Context context) {
        if (instance == null) {
            instance = new DatabaseClient(context);
        }
        return instance;
    }

    public AppDatabase getAppDatabase() {
        return appDatabase;
    }
}