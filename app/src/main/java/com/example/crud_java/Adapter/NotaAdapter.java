package com.example.crud_java.Adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.widget.EditText;
import android.widget.Toast;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.crud_java.R;
import com.example.crud_java.database.AppDatabase;
import com.example.crud_java.database.DatabaseClient;
import com.example.crud_java.model.Nota;

import java.util.List;

public class NotaAdapter extends RecyclerView.Adapter<NotaAdapter.NotaViewHolder> {

    private AppDatabase db;
    private Context context;
    private List<Nota> notas;

    public NotaAdapter(Context context, List<Nota> notas) {
        this.context = context;
        this.notas = notas;
        this.db = DatabaseClient.getInstance(context).getAppDatabase();
    }

    @NonNull
    @Override
    public NotaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_nota, parent, false);
        return new NotaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NotaViewHolder holder, int position) {
        Nota nota = notas.get(position);
        holder.textNota.setText(nota.getTexto());

        // Clique simples -> Editar nota
        holder.itemView.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(v.getContext());
            builder.setTitle("Editar Nota");

            final EditText input = new EditText(v.getContext());
            input.setText(nota.getTexto());
            builder.setView(input);

            builder.setPositiveButton("Salvar", (dialog, which) -> {
                String novoTexto = input.getText().toString().trim();
                if (!novoTexto.isEmpty()) {
                    nota.setTexto(novoTexto);
                    db.notaDao().update(nota);
                    setNotas(db.notaDao().getAll());
                    Toast.makeText(v.getContext(), "Nota atualizada!", Toast.LENGTH_SHORT).show();
                }
            });

            builder.setNegativeButton("Cancelar", (dialog, which) -> dialog.cancel());
            builder.show();
        });

        // Clique longo -> Excluir nota
        holder.itemView.setOnLongClickListener(v -> {
            new AlertDialog.Builder(v.getContext())
                    .setTitle("Excluir Nota")
                    .setMessage("Deseja realmente excluir esta nota?")
                    .setPositiveButton("Sim", (dialog, which) -> {
                        db.notaDao().delete(nota);
                        setNotas(db.notaDao().getAll());
                        Toast.makeText(v.getContext(), "Nota excluída!", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Não", null)
                    .show();

            return true;
        });
    }

    @Override
    public int getItemCount() {
        return notas.size();
    }

    // Atualiza a lista
    public void setNotas(List<Nota> notas) {
        this.notas = notas;
        notifyDataSetChanged();
    }

    static class NotaViewHolder extends RecyclerView.ViewHolder {
        TextView textNota;

        public NotaViewHolder(@NonNull View itemView) {
            super(itemView);
            textNota = itemView.findViewById(R.id.textNota);
        }
    }
}
