package com.example.dao;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.dao.R;

import java.util.List;

public class ListaChamadosActivity extends AppCompatActivity {

    private RecyclerView recyclerChamados;

    private ChamadoAdapter adapter;
    private ChamadoDAO dao;

    private List<Chamado> listaChamados;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_chamados);

        recyclerChamados = findViewById(R.id.recyclerChamados);

        recyclerChamados.setLayoutManager(
                new LinearLayoutManager(this)
        );

        recyclerChamados.setHasFixedSize(true);

        dao = new ChamadoDAO(this);

        listaChamados = dao.listarChamados();


        adapter = new ChamadoAdapter(this, listaChamados);

        recyclerChamados.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();


        listaChamados = dao.listarChamados();

        adapter = new ChamadoAdapter(this, listaChamados);

        recyclerChamados.setAdapter(adapter);
    }
}