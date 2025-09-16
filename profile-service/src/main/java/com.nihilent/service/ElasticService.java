package com.nihilent.service;

import com.nihilent.model.Profile;
import org.elasticsearch.action.index.IndexRequest;
import org.elasticsearch.action.index.IndexResponse;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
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

    public String indexUser(Profile profile) throws IOException {
        System.out.println("In service");
//        IndexRequest request = new IndexRequest("user")
//                .id(String.valueOf(user.getId()))
//                .source(user, XContentType.JSON);
//        System.out.println("After req sent");

        Map<String, Object> profileData = new HashMap<>();
        profileData.put("id", profile.getId());
        profileData.put("firstName", profile.getCompanyName());
        profileData.put("lastName", profile.getMarketSector());
        profileData.put("email", profile.getClientType());
        profileData.put("password", profile.getApiProfileId());

        IndexRequest request = new IndexRequest("user") // index name
                .id(String.valueOf(profile.getId()))
                .source(profileData); // data to index


        IndexResponse response = client.index(request, RequestOptions.DEFAULT);

        return response.getResult().name();// Or response.getResult().name()

    }

}
