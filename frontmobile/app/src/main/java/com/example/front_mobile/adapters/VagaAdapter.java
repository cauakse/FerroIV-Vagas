package com.example.front_mobile.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.front_mobile.R;
import com.example.front_mobile.models.Vaga;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;


public class VagaAdapter extends RecyclerView.Adapter<VagaAdapter.VagaViewHolder> {

    private List<Vaga> vagaList;
    private List<Vaga> vagaListTotal;
    private OnVagaClickListener listener;

    public interface OnVagaClickListener {
        void onInterestButtonClick(Vaga vaga);
    }

    public VagaAdapter(List<Vaga> vagaList, OnVagaClickListener listener) {
        this.vagaList = vagaList;
        this.vagaListTotal = new ArrayList<>(vagaList); //copia para filtros
        this.listener = listener;
    }

    @NonNull
    @Override
    public VagaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.vaga_item, parent, false);
        return new VagaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VagaViewHolder holder, int cargo) {
        Vaga vaga = vagaList.get(cargo);
        holder.bind(vaga, listener);
    }

    @Override
    public int getItemCount() {
        return vagaList.size();
    }


    public void filter(String searchText) { //filtra a lista de vagas baseado no texto de busca
        vagaList.clear();
        
        if (searchText == null || searchText.trim().isEmpty()) {
            vagaList.addAll(vagaListTotal);
        } else {
            String searchLower = searchText.toLowerCase().trim();
            for (Vaga vaga : vagaListTotal) {
                if (vaga.matchesSearch(searchLower)) {
                    vagaList.add(vaga);
                }
            }
        }
        
        notifyDataSetChanged();
    }

    //ViewHolder para cada item da lista
    static class VagaViewHolder extends RecyclerView.ViewHolder {
        
        private ImageView logoEmpresa;
        private TextView nomeEmpresa;
        private TextView cargo;
        private TextView local;
        private TextView regime;
        private TextView jornada;
        private TextView salario;
        private MaterialButton btnInteresse;

        public VagaViewHolder(@NonNull View itemView) {
            super(itemView);
            
            logoEmpresa = itemView.findViewById(R.id.logoEmpresa);
            nomeEmpresa = itemView.findViewById(R.id.nomeEmpresa);
            cargo = itemView.findViewById(R.id.cargo);
            local = itemView.findViewById(R.id.local);
            regime = itemView.findViewById(R.id.regime);
            jornada = itemView.findViewById(R.id.jornada);
            salario = itemView.findViewById(R.id.salario);
            btnInteresse = itemView.findViewById(R.id.btnInteresse);
        }

        public void bind(Vaga vaga, OnVagaClickListener listener) {
            
            logoEmpresa.setImageResource(vaga.getLogoEmpresa());
            nomeEmpresa.setText(vaga.getNomeEmpresa());
            cargo.setText(vaga.getCargo());
            local.setText(vaga.getCidade() + ", " + vaga.getEstado());
            regime.setText(vaga.getRegime());
            jornada.setText(vaga.getJornada());
            salario.setText(vaga.getSalario());

            btnInteresse.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onInterestButtonClick(vaga);
                }
            });

        }
    }
}

