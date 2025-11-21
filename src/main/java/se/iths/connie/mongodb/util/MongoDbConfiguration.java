package se.iths.connie.mongodb.util;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class MongoDbConfiguration {
    public static final String CONNECTION_STRING = "mongodb+srv://Testuser:Test9876@cluster0.9vab5qz.mongodb.net/moviestest?retryWrites=true&w=majority&authSource=admin";
    private static final String DATABASE_NAME = "moviestest";
    private static MongoClient mongoClient;

    private MongoDbConfiguration() {
    }

    public static String getConnectionString() {
        return CONNECTION_STRING;
    }

    public static MongoClient createClient() {
        return MongoClients.create(CONNECTION_STRING);
    }

    public static MongoClient getClient() {
        if (mongoClient == null) {
            mongoClient = MongoClients.create(CONNECTION_STRING);
        }
        return mongoClient;
    }

    public static MongoDatabase getDatabase() {
        return getClient().getDatabase(DATABASE_NAME);
    }

    public static MongoCollection<Document> getMoviesCollection(MongoClient client) {
        MongoDatabase db = client.getDatabase(DATABASE_NAME);
        return getDatabase().getCollection("movies");
    }

    public static void close() {
        if (mongoClient != null) {
            mongoClient.close();
        }
    }
}
