package org.example.vagasonlinebe.entities;

import org.bson.types.ObjectId;

public class Cargo {
    private String nome;
    private ObjectId _id;

    public Cargo(String nome, ObjectId _id) {
        this._id = _id;
        this.nome = nome;
    }

    public Cargo() {
    }

    public ObjectId get_id() {
        return _id;
    }

    public void set_id(ObjectId _id) {
        this._id = _id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return nome;
    }
}
