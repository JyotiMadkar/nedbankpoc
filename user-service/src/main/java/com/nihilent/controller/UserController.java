package com.nihilent.controller;


import com.nihilent.model.User;
import com.nihilent.repository.UserRepository;
import com.nihilent.service.ElasticService;
import org.apache.http.HttpHost;
import org.elasticsearch.action.index.IndexRequest;
import org.elasticsearch.action.index.IndexResponse;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestClient;
import org.elasticsearch.client.RestHighLevelClient;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.elasticsearch.xcontent.XContentType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/user-service/v1")
@CrossOrigin(origins = "http://localhost:4200")
public class UserController {

    private static final Logger LOGGER = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private final UserRepository userRepository;
    private final ElasticService elasticService;

    @Autowired
    public UserController(ElasticService elasticService, UserRepository userRepository) {
        this.elasticService = elasticService;
        this.userRepository = userRepository;
    }

    @PostMapping("/register")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        try {
            User usr = new User(501L, "Alice", "Mense", "mense@gmail.com", "abiueie");
            ObjectMapper mapper = new ObjectMapper();
            String empJson = mapper.writeValueAsString(user);

            String elasticId = elasticService.indexUser(user);
            System.out.println("Indexed user with ID: " + elasticId);

            User savedUser = userRepository.save(user);
            return ResponseEntity.ok(savedUser);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

//    @PostMapping("/register")
//    public User registerUser (@RequestBody User user) {
//        LOGGER.info("Users add: {}", user);
//
//
//        // Create the REST client
//        try (RestHighLevelClient client = new RestHighLevelClient(
//                RestClient.builder(new HttpHost("localhost", 9200, "http"))
//                        .setRequestConfigCallback(
//                                requestConfigBuilder -> requestConfigBuilder
//                                        .setConnectTimeout(7000)
//                                        .setSocketTimeout(60000)
//                        )
//        )) {
//
//            User emp = new User(user.getId(), "Elon", "Musk",  "pqr@gmail.com","bsdnbc" );
//
//            IndexRequest indexRequest = new IndexRequest("emp");
//           indexRequest.id("003");
//           IndexRequest source = indexRequest.source(emp,
//                    XContentType.JSON);
//            IndexResponse indexResponse = client.index(indexRequest, RequestOptions.DEFAULT);
//            System.out.println("response id: "+indexResponse.getId());
//            System.out.println("response name: "+indexResponse.getResult().name());
//
//
//            return userRepository.save(user);
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//        return user;
//    }


    @PostMapping("/login")
    public Optional<User> login(@RequestBody User user) {
       // return this.userRepository.findById(id);
        Optional <User> res = userRepository.findUserByEmail(user.getEmail());

        if (res.isPresent()) {
            System.out.println(res.get());
        } else {
            System.out.printf("No user found with email");
        }
        return res;
    }

    @GetMapping("/getUserById/{id}")
    public User getUserById(@PathVariable("id") Long id){
        LOGGER.info("Get User details By ID");

        User pf= userRepository.findById(id).get();
        if(pf!=null) {

            LOGGER.info("User found:" + pf);
            return pf;
        }else {
            LOGGER.error("User not found with id{}", id);
        }
        return new User();
    }

}
