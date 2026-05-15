package com.example.dao;

public class CadastroChamadoActivity {

    private int id;
    private String titulo;
    private String descricao;
    private String local;
    private String tipo;
    private String status;
    private String solucao;
    private String dataCadastro;

    public CadastroChamadoActivity() {
    }

    public CadastroChamadoActivity(int id, String titulo, String descricao,
                                   String local, String tipo,
                                   String status, String solucao,
                                   String dataCadastro) {

        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.local = local;
        this.tipo = tipo;
        this.status = status;
        this.solucao = solucao;
        this.dataCadastro = dataCadastro;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }


    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }


    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }


    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }


    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


    public String getSolucao() {
        return solucao;
    }

    public void setSolucao(String solucao) {
        this.solucao = solucao;
    }


    public String getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(String dataCadastro) {
        this.dataCadastro = dataCadastro;
    }
}