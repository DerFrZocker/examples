package de.derfrzocker.example;

import com.mongodb.client.MongoClient;
import io.quarkus.logging.Log;
import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;

@ApplicationScoped
public class Application {

    @Inject
    MongoClient client;

    public void start(@Observes StartupEvent event) {

        Log.info(client.getDatabase("playground").getCollection("playground").countDocuments());
    }
}
