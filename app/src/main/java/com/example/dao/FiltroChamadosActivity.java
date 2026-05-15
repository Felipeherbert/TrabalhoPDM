package com.example.dao;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.dao.R;
// Removidos os imports de subpastas que não existem fisicamente
import java.util.List;
import java.util.ArrayList;

public class FiltroChamadosActivity extends AppCompatActivity {

    private Spinner spinnerFiltroStatus;
    private Button btnFiltrar;
    private RecyclerView recyclerChamados;

    private ChamadoDAO dao;
    private ChamadoAdapter adapter;

    private List<Chamado> listaChamados = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_filtro_chamados);

        spinnerFiltroStatus = findViewById(R.id.spinnerFiltroStatus);
        btnFiltrar = findViewById(R.id.btnFiltrar);
        recyclerChamados = findViewById(R.id.recyclerChamados);

        dao = new ChamadoDAO(this);

        recyclerChamados.setLayoutManager(
                new LinearLayoutManager(this)
        );

        recyclerChamados.setHasFixedSize(true);

        String[] status = {
                "Aberto",
                "Em atendimento",
                "Concluído"
        };

        ArrayAdapter<String> spinnerAdapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        status
                );

        spinnerAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerFiltroStatus.setAdapter(spinnerAdapter);

        btnFiltrar.setOnClickListener(v -> {

            String statusSelecionado =
                    spinnerFiltroStatus
                            .getSelectedItem()
                            .toString();

            listaChamados = dao.listarPorStatus(statusSelecionado);
            adapter = new ChamadoAdapter(this, listaChamados);
            recyclerChamados.setAdapter(adapter);
        });
    }
}