package com.example.front_mobile;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.front_mobile.utils.FormataUtil;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class InscricaoActivity extends AppCompatActivity {

    public static final String EXTRA_VAGA_ID = "VAGA_ID";
    public static final String EXTRA_VAGA_CARGO = "VAGA_CARGO";
    public static final String EXTRA_VAGA_EMPRESA = "VAGA_EMPRESA";
    private TextView tvCargoVaga;
    private TextView tvEmpresaVaga;
    private TextInputLayout tilNome, tilCpf, tilEmail, tilTelefone;
    private TextInputEditText etNome, etCpf, etEmail, etTelefone;
    private MaterialButton btnConfirmarInteresse;
    private int vagaId;
    private String vagaCargo;
    private String vagaEmpresa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inscricao);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        receberDadosVaga();
        initViews();
        configurarMascaras();
        configurarEventos();
    }

    private void receberDadosVaga() {
        vagaId = getIntent().getIntExtra(EXTRA_VAGA_ID, -1);
        vagaCargo = getIntent().getStringExtra(EXTRA_VAGA_CARGO);
        vagaEmpresa = getIntent().getStringExtra(EXTRA_VAGA_EMPRESA);
    }


    private void initViews() {
        tvCargoVaga = findViewById(R.id.tvCargoVaga);
        tvEmpresaVaga = findViewById(R.id.tvEmpresaVaga);
        tilNome = findViewById(R.id.tilNome);
        tilCpf = findViewById(R.id.tilCpf);
        tilEmail = findViewById(R.id.tilEmail);
        tilTelefone = findViewById(R.id.tilTelefone);
        etNome = findViewById(R.id.etNome);
        etCpf = findViewById(R.id.etCpf);
        etEmail = findViewById(R.id.etEmail);
        etTelefone = findViewById(R.id.etTelefone);
        btnConfirmarInteresse = findViewById(R.id.btnConfirmarInteresse);

        tvCargoVaga.setText(vagaCargo);
        tvEmpresaVaga.setText(vagaEmpresa);
    }

    private void configurarMascaras() {
        etCpf.addTextChangedListener(FormataUtil.mascaraCpf(etCpf));
        etTelefone.addTextChangedListener(FormataUtil.mascaraTelefone(etTelefone));
    }

    private void configurarEventos() {
        btnConfirmarInteresse.setOnClickListener(v -> validarEEnviar());
    }

    private void validarEEnviar() {
        limparErros();

        String nome = etNome.getText().toString().trim();
        String cpf = etCpf.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String telefone = etTelefone.getText().toString().trim();

        boolean isValido = true;

        // Validar nome
        if (nome.isEmpty()) {
            tilNome.setError("Nome é obrigatório");
            isValido = false;
        } else if (!FormataUtil.validaNome(nome)) {
            tilNome.setError("Digite nome e sobrenome");
            isValido = false;
        }

        if (cpf.isEmpty()) {
            tilCpf.setError("CPF é obrigatório");
            isValido = false;
        } else if (!FormataUtil.validaCpf(cpf)) {
            tilCpf.setError("CPF inválido");
            isValido = false;
        }

        if (email.isEmpty()) {
            tilEmail.setError("E-mail é obrigatório");
            isValido = false;
        } else if (!FormataUtil.validaEmail(email)) {
            tilEmail.setError("E-mail inválido");
            isValido = false;
        }

        if (telefone.isEmpty()) {
            tilTelefone.setError("Telefone é obrigatório");
            isValido = false;
        } else if (!FormataUtil.validaTelefone(telefone)) {
            tilTelefone.setError("Telefone inválido");
            isValido = false;
        }

        if (isValido) {
            enviarInscricao(nome, cpf, email, telefone);
        }
    }

    private void limparErros() {
        tilNome.setError(null);
        tilCpf.setError(null);
        tilEmail.setError(null);
        tilTelefone.setError(null);
    }

    private void enviarInscricao(String nome, String cpf, String email, String telefone) {
        //msg de sucesso
        Toast.makeText(this, 
            "Interesse confirmado!\n\n" +
            "Vaga: " + vagaCargo + "\n" +
            "Candidato: " + nome + "\n" +
            "CPF: " + cpf + "\n" +
            "E-mail: " + email + "\n" +
            "Telefone: " + telefone,
            Toast.LENGTH_LONG).show();


        //volta pra tela inicial
        btnConfirmarInteresse.postDelayed(() -> finish(), 2000);
    }

}

