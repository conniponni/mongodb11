package se.iths.connie.mongodb.dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.result.InsertOneResult;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;
import se.iths.connie.mongodb.model.Movie;

import java.util.ArrayList;
import java.util.List;

public class MoviesMovieDAO implements MovieDAO<Movie> {
    private final MongoCollection<Document> collection;

    public MoviesMovieDAO(MongoDatabase database) {
        this.collection = database.getCollection("Movies");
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
    public List<Movie> findAll() {
        List<Document> movies = collection.find().into(new ArrayList<>());
        movies.stream()
                .map(document -> Movie.fromDocument(document))
                .toList();
        return List.of();
    }

    @Override
    public Movie findByTitle(String title) {
        Bson filter = Filters.eq("title", title);
        Document document = collection.find(filter).first();
        return Movie.fromDocument(document);
    }

    @Override
    public void update(String title, int year) {
    }

    @Override
    public void delete(String title) {

    }
}
