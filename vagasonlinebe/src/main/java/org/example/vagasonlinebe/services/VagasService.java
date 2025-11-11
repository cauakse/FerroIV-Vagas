package org.example.vagasonlinebe.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.mongodb.client.*;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.InsertOneResult;
import com.mongodb.client.result.UpdateResult;
import org.bson.Document;
import org.bson.types.ObjectId;
import org.example.vagasonlinebe.entities.Vaga;
import org.example.vagasonlinebe.repositories.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class VagasService {
    private final ObjectMapper objectMapper;

    @Autowired
    Repository repository;

    public VagasService(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public List<Vaga> getAll(){
        List<Vaga> vagaList = new ArrayList<>();
        try {
            MongoCursor<Document> cursor = repository.getCursor("vagas");
            while (cursor.hasNext()){
                vagaList.add(new Gson().fromJson(cursor.next().toJson(),Vaga.class));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return vagaList;
    }

    public Object getById(String id) {
        return true;
    }

    public Object alterarVaga(Vaga vaga) {
        try{
            MongoCollection<Document> collection = repository.getCollection("vagas");
            Document updatedVaga = Document.parse(new Gson().toJson(vaga));
            updatedVaga.remove("_id");
            Document updateOperation = new Document("$set", updatedVaga);
            UpdateResult result = collection.updateOne(new Document("registro", vaga.getRegistro()), updateOperation);
            if (result.getModifiedCount() > 0){
                return vaga;
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    public Object criarVaga(Vaga vaga) {
        try {
            InsertOneResult result = repository.collection.insertOne(Document.parse(new Gson().toJson(vaga)));
            if (result.getInsertedId() != null){
                vaga.set_id(result.getInsertedId().asObjectId().getValue());
                return vaga;
            }
        }catch (Exception e ){
            System.out.println(e.getMessage());
        }
        return null;
    }

    public Object deletarVaga(String registro) {
        try{
            MongoCollection<Document> collection = repository.getCollection("vagas");
            DeleteResult result = collection.deleteOne(new Document("registro", registro));
            if (result.getDeletedCount() > 0){
                return "Vaga deletada com sucesso";
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }
}
