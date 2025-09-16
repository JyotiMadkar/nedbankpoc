package com.nihilent.service;

import com.nihilent.model.User;
import org.elasticsearch.action.index.IndexRequest;
import org.elasticsearch.action.index.IndexResponse;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.xcontent.XContentType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Service
public class ElasticService {
    private final RestHighLevelClient client;

    @Autowired
    public ElasticService(RestHighLevelClient client) {
        this.client = client;
    }

    public String indexUser(User user) throws IOException {
        System.out.println("In service");
//        IndexRequest request = new IndexRequest("user")
//                .id(String.valueOf(user.getId()))
//                .source(user, XContentType.JSON);
//        System.out.println("After req sent");

        Map<String, Object> userData = new HashMap<>();
        userData.put("id", user.getId());
        userData.put("firstName", user.getFirstName());
        userData.put("lastName", user.getLastName());
        userData.put("email", user.getEmail());
        userData.put("password", user.getPassword());

        IndexRequest request = new IndexRequest("user") // index name
                .id(String.valueOf(user.getId()))
                .source(userData); // data to index


        IndexResponse response = client.index(request, RequestOptions.DEFAULT);

        return response.getId(); // Or response.getResult().name()

    }

}
