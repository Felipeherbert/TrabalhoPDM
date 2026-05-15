package com.example.dao;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AtendimentoChamadoActivity extends AppCompatActivity {

    private EditText edtSolucao;
    private Spinner spinnerStatus;
    private Button btnSalvarAtendimento;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_atendimento_chamado);


        edtSolucao = findViewById(R.id.edtSolucao);
        spinnerStatus = findViewById(R.id.spinnerStatus);
        btnSalvarAtendimento = findViewById(R.id.btnSalvarAtendimento);

        String[] statusOpcoes = {
                "Em atendimento",
                "Concluído"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                statusOpcoes
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerStatus.setAdapter(adapter);

        btnSalvarAtendimento.setOnClickListener(v -> {
            String solucao = edtSolucao.getText().toString();
            String statusSelecionado = spinnerStatus.getSelectedItem().toString();

            if (solucao.isEmpty()) {
                edtSolucao.setError("Digite a solução");
                return;
            }

            Toast.makeText(this, "Atendimento salvo com sucesso!", Toast.LENGTH_SHORT).show();

            finish();
        });
    }
}