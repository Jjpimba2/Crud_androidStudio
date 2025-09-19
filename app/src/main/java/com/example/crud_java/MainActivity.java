package com.example.crud_java;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import com.example.crud_java.Adapter.NotaAdapter;
import com.example.crud_java.database.DatabaseClient;
import com.example.crud_java.model.Nota;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private NotaAdapter Adapter;
    private EditText inputNota;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputNota = findViewById(R.id.inputNota);
        RecyclerView recyclerView = findViewById(R.id.recyclerView);

        // Configura RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        List<Nota> listaNotas = DatabaseClient.getInstance(this)
                .getAppDatabase()
                .notaDao()
                .getAll();

        Adapter = new NotaAdapter(this, listaNotas);
        recyclerView.setAdapter(Adapter);
    }

    // Botão "Adicionar"
    public void adicionarNota(View view) {
        String texto = inputNota.getText().toString();

        if (!texto.isEmpty()) {
            Nota nota = new Nota(texto);
            DatabaseClient.getInstance(this).getAppDatabase().notaDao().insert(nota);

            // Atualiza lista
            Adapter.setNotas(DatabaseClient.getInstance(this).getAppDatabase().notaDao().getAll());

            inputNota.setText("");
            Toast.makeText(this, "Nota adicionada!", Toast.LENGTH_SHORT).show();
        }
    }
}
