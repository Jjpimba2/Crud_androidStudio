package com.example.crud_java.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

// Representa uma tabela chamada "notas" no SQLite
@Entity(tableName = "notas")
public class Nota {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String texto;

    public Nota(String texto) {
        this.texto = texto;
    }

    // Getters e Setters
    public int getId() { return id; }

    public void setId(int id) { this.id = id; }

    public String getTexto() { return texto; }

    public void setTexto(String texto) { this.texto = texto; }
}