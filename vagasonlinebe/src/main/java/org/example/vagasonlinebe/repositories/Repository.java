package org.example.vagasonlinebe.repositories;

import com.mongodb.client.*;
import org.bson.Document;
import org.springframework.stereotype.Service;

@Service
public class Repository {
    public static String connectionString = "mongodb://localhost:27017";
    public static MongoClient mongoClient;
    public static MongoDatabase database;
    public static MongoCollection<Document> collection;
    public static MongoCursor<Document> cursor;

    public Repository(){
        connectionString = "mongodb://localhost:27017";
        mongoClient = MongoClients.create(connectionString);
        database = mongoClient.getDatabase("vagas_online");
    }

    public MongoCursor<Document> getCursor(String collectionName){
        collection = database.getCollection(collectionName);
        cursor = collection.find().iterator();
        return cursor;
    }

    public MongoCollection<Document> getCollection(String collectionName){
        return database.getCollection(collectionName);
    }
}

