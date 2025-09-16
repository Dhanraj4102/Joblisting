package com.Dhanraj.joblisting.repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.convert.MongoConverter;
import org.springframework.stereotype.Component;

import com.Dhanraj.joblisting.model.Post;
import com.mongodb.client.AggregateIterable;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

@Component
public class SearchRepositoryImpl implements SearchRepository {

    @Autowired
    MongoClient client;

    @Autowired
    MongoConverter converter;

    @Override
    public List<Post> findByText(String text) {
        List<Post> posts = new ArrayList<>();
        
        MongoDatabase database = client.getDatabase("Dhanraj");
        MongoCollection<Document> collection = database.getCollection("JobPost");
        
        AggregateIterable<Document> result = collection.aggregate(Arrays.asList(
                new Document("$search",
                        new Document("text",
                                new Document("query", text)
                                        .append("path", Arrays.asList("skills", "profile", "description")))),
                new Document("$sort", new Document("experience", 1L)),
                new Document("$limit", 5L)
        ));
        
        result.forEach(doc -> posts.add(converter.read(Post.class, doc)));

        return posts;
    }
}
