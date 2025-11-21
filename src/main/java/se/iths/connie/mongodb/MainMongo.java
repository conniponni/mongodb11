package se.iths.connie.mongodb;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import org.bson.Document;
import se.iths.connie.mongodb.dao.MovieDocumentDAO;
import se.iths.connie.mongodb.util.MongoDbConfiguration;

public class MainMongo {
    public static void main(String[] args) {
        System.out.println("Connecting to MongoDB using: " + MongoDbConfiguration.getConnectionString());
        try (MongoClient client = MongoDbConfiguration.createClient()) {

            MongoCollection<Document> moviesCollection = MongoDbConfiguration.getMoviesCollection(client);

            MovieDocumentDAO movieDAO = new MovieDocumentDAO(moviesCollection);

            movieDAO.insert("Inception", 2010);
            movieDAO.insert("Interstellar", 2014);

            System.out.println("All movies:");
            movieDAO.findAll().forEach(m -> System.out.println(m.toJson()));

            System.out.println("Find 'Inception':");
            Document inception = movieDAO.findByTitle("Inception");
            System.out.println(inception != null ? inception.toJson() : "Not found");

            movieDAO.update("Inception", 2011);

            movieDAO.delete("NonExistingMovie");

        } catch (Exception e) {
            e.printStackTrace();

        }
    }
}