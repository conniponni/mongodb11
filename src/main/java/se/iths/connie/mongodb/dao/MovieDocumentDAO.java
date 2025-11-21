package se.iths.connie.mongodb.dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.InsertOneResult;
import com.mongodb.client.result.UpdateResult;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.ArrayList;
import java.util.List;

public class MovieDocumentDAO implements MovieDAO<Document> {
    private final MongoCollection<Document> collection;

    public MovieDocumentDAO(MongoCollection<Document> collection) {
        this.collection = collection;
    }

    @Override
    public void insert(String title, int year) {
        Document movie = new Document("_id", new ObjectId())
                .append("title", title)
                .append("year", year);

        InsertOneResult result = collection.insertOne(movie);

        if (result.wasAcknowledged()) {
            System.out.println("Movie added: " + title + " (ID: " + result.getInsertedId() + ")");
        } else {
            System.out.println("Failure in adding movie: " + title);
        }
    }


    @Override
    public List<Document> findAll() {
        return collection.find().into(new ArrayList<>());
    }

    @Override
    public Document findByTitle(String title) {
        return collection.find(Filters.eq("title", title)).first();
    }

    @Override
    public void update(String title, int year) {
        UpdateResult result = collection.updateOne(
                Filters.eq("title", title),
                Updates.set("year", year)
        );
        if (result.getModifiedCount() > 0) {
            System.out.println("Movie updated: " + title + " to year " + year);
        } else {
            System.out.println("No movie was found by title: " + title);
        }

    }

    @Override
    public void delete(String title) {
        DeleteResult result = collection.deleteOne(Filters.eq("title", title));
        if (result.getDeletedCount() > 0) {
            System.out.println("Movie removed: " + title);
        } else {
            System.out.println("No movie was found by title: " + title);
        }

    }
}
