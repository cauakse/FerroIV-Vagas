package com.example.front_mobile;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.front_mobile.adapters.VagaAdapter;
import com.example.front_mobile.models.Vaga;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements VagaAdapter.OnVagaClickListener {

    private RecyclerView recyclerView;
    private VagaAdapter vagaAdapter;
    private EditText searchEditText;
    private TextView emptyStateTextView;
    private List<Vaga> vagasMockadas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        vagasMockadas = createMock(); //criando os dados 
        setupRecyclerView(); //Configurar RecyclerView
        setupSearch(); //bsuca
    }

    private void initViews() {
        recyclerView = findViewById(R.id.vagasRecyclerView);
        searchEditText = findViewById(R.id.searchEditText);
        emptyStateTextView = findViewById(R.id.emptyStateTextView);
    }

    private void setupRecyclerView() {
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        vagaAdapter = new VagaAdapter(vagasMockadas, this);
        recyclerView.setAdapter(vagaAdapter);
    }

    private void setupSearch() {
        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                vagaAdapter.filter(s.toString()); //filtrar a lista
                updateEmptyState();
            }

            @Override
            public void afterTextChanged(Editable s) {
                
            }
        });
    }

    private void updateEmptyState() {
        if (vagaAdapter.getItemCount() == 0) {
            emptyStateTextView.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            emptyStateTextView.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
        }
    }


    private List<Vaga> createMock() {
        List<Vaga> vagas = new ArrayList<>();

        vagas.add(new Vaga(
                1,
                "TechCorp Solutions",
                "Desenvolvedor Android Pleno",
                "São Paulo",
                "SP",
                "CLT",
                "40h/semana",
                "R$ 6.000 - R$ 8.000",
                R.drawable.undraw_programming_j1zw
        ));

        vagas.add(new Vaga(
                2,
                "Inovação Digital LTDA",
                "Analista de Sistemas Sênior",
                "Rio de Janeiro",
                "RJ",
                "PJ",
                "Flexível",
                "R$ 8.000 - R$ 10.000",
                R.drawable.undraw_server_status_7viz
        ));

        vagas.add(new Vaga(
                3,
                "Startup Tech",
                "Desenvolvedor Mobile Junior",
                "Curitiba",
                "PR",
                "CLT",
                "40h/semana",
                "R$ 3.500 - R$ 5.000",
                R.drawable.undraw_thought_process_ze2r
        ));

        vagas.add(new Vaga(
                4,
                "Consultoria Premium",
                "Gerente de Projetos",
                "Belo Horizonte",
                "MG",
                "CLT",
                "44h/semana",
                "R$ 9.000 - R$ 12.000",
                R.drawable.undraw_spreadsheets_bh6n
        ));

        vagas.add(new Vaga(
                5,
                "SoftHouse Brasil",
                "Desenvolvedor Full Stack",
                "Porto Alegre",
                "RS",
                "PJ",
                "Remoto",
                "R$ 7.000 - R$ 9.500",
                R.drawable.undraw_services_dhxj
        ));

        vagas.add(new Vaga(
                6,
                "Empresa de Tecnologia",
                "QA Automation Engineer",
                "Brasília",
                "DF",
                "CLT",
                "40h/semana",
                "R$ 5.500 - R$ 7.500",
                R.drawable.undraw_adjust_settings_6pis
        ));

        vagas.add(new Vaga(
                7,
                "Digital Services",
                "UX/UI Designer",
                "Florianópolis",
                "SC",
                "PJ",
                "Flexível",
                "R$ 4.500 - R$ 6.500",
                R.drawable.undraw_predictive_analytics_6gsu
        ));

        return vagas;
    }

    @Override
    public void onInterestButtonClick(Vaga vaga) {
        // Navegar para tela de inscrição
        Intent intent = new Intent(this, InscricaoActivity.class);
        intent.putExtra(InscricaoActivity.EXTRA_VAGA_ID, vaga.getId());
        intent.putExtra(InscricaoActivity.EXTRA_VAGA_CARGO, vaga.getCargo());
        intent.putExtra(InscricaoActivity.EXTRA_VAGA_EMPRESA, vaga.getNomeEmpresa());
        startActivity(intent);
    }
}
