package org.example.vagasonlinebe.services;

import com.google.gson.Gson;
import com.mongodb.client.MongoCursor;
import org.bson.Document;
import org.example.vagasonlinebe.entities.Empresa;
import org.example.vagasonlinebe.repositories.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmpresasService {

    @Autowired
    Repository repository;

    public List<Empresa> getAll(){
        List<Empresa> empresaList = new ArrayList<>();
        try {
            MongoCursor<Document> cursor = repository.getCursor("empresas");
            while (cursor.hasNext()){
                empresaList.add(new Gson().fromJson(cursor.next().toJson(),Empresa.class));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return empresaList;
    }
}
