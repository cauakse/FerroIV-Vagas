package com.example.front_mobile.models;

public class Vaga {
    private int id;
    private String nomeEmpresa;
    private String cargo;
    private String cidade;
    private String estado;
    private String regime;
    private String jornada; 
    private String salario; 
    private int logoEmpresa; 

    public Vaga(int id, String nomeEmpresa, String cargo, String cidade, String estado,
               String regime, String jornada, String salario, int logoEmpresa) {
        this.id = id;
        this.nomeEmpresa = nomeEmpresa;
        this.cargo = cargo;
        this.cidade = cidade;
        this.estado = estado;
        this.regime = regime;
        this.jornada = jornada;
        this.salario = salario;
        this.logoEmpresa = logoEmpresa;
    }

    public int getId() {
        return id;
    }

    public String getNomeEmpresa() {
        return nomeEmpresa;
    }

    public String getCargo() {
        return cargo;
    }

    public String getCidade() {
        return cidade;
    }

    public String getEstado() {
        return estado;
    }

    public String getRegime() {
        return regime;
    }

    public String getJornada() {
        return jornada;
    }

    public String getSalario() {
        return salario;
    }

    public int getLogoEmpresa() {
        return logoEmpresa;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNomeEmpresa(String nomeEmpresa) {
        this.nomeEmpresa = nomeEmpresa;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setRegime(String regime) {
        this.regime = regime;
    }

    public void setJornada(String jornada) {
        this.jornada = jornada;
    }

    public void setSalario(String salario) {
        this.salario = salario;
    }

    public void setLogoEmpresa(int logoEmpresa) {
        this.logoEmpresa = logoEmpresa;
    }

    public boolean matchesSearch(String searchText) {
        if (searchText == null || searchText.trim().isEmpty()) {
            return true;
        }
        String lowerCaseSearch = searchText.toLowerCase().trim();
        return cargo.toLowerCase().contains(lowerCaseSearch) ||
               nomeEmpresa.toLowerCase().contains(lowerCaseSearch);
    }
}

