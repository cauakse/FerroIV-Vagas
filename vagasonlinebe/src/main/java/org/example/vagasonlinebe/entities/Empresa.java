package org.example.vagasonlinebe.entities;

import org.bson.types.ObjectId;

public class Empresa {
    private String nome_fantasia;
    private String razao_social;
    private String tipo;
    private ObjectId _id;

    public Empresa(String nome_fantasia, String razao_social, String tipo, ObjectId _id) {
        this._id = _id;
        this.nome_fantasia = nome_fantasia;
        this.razao_social = razao_social;
        this.tipo = tipo;
    }

    public Empresa() {
    }

    public ObjectId get_id() {
        return _id;
    }

    public void set_id(ObjectId _id) {
        this._id = _id;
    }

    public String getNome_fantasia() {
        return nome_fantasia;
    }

    public void setNome_fantasia(String nome_fantasia) {
        this.nome_fantasia = nome_fantasia;
    }

    public String getRazao_social() {
        return razao_social;
    }

    public void setRazao_social(String razao_social) {
        this.razao_social = razao_social;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
