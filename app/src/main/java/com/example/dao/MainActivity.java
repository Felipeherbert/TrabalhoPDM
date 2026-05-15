package com.example.dao;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import com.example.dao.R;


public class MainActivity extends AppCompatActivity {

    private Button btnCadastrar;
    private Button btnListar;
    private Button btnFiltrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        btnCadastrar = findViewById(R.id.btnCadastrar);
        btnListar = findViewById(R.id.btnListar);
        btnFiltrar = findViewById(R.id.btnFiltrar);

        btnCadastrar.setOnClickListener(v -> {

            Intent intent = new Intent(this, AtendimentoChamadoActivity.class);

            startActivity(intent);
        });

        btnListar.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    ListaChamadosActivity.class
            );

            startActivity(intent);
        });

        btnFiltrar.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    FiltroChamadosActivity.class
            );

            startActivity(intent);
        });
    }
}