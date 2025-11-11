package org.example.vagasonlinebe.services;

import com.google.gson.Gson;
import com.mongodb.client.MongoCursor;
import org.bson.Document;
import org.example.vagasonlinebe.entities.Cargo;
import org.example.vagasonlinebe.entities.Vaga;
import org.example.vagasonlinebe.repositories.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CargosService {

    @Autowired
    Repository repository;

    public Object getAll() {
        List<Cargo> cargoList = new ArrayList<>();
        try{
            MongoCursor<Document> cursor = repository.getCursor("cargos");
            while (cursor.hasNext()){
                cargoList.add(new Gson().fromJson(cursor.next().toJson(), Cargo.class));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return cargoList;
    }
}
