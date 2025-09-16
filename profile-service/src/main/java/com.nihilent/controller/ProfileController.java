package com.nihilent.controller;


import com.google.gson.Gson;

import com.nihilent.model.Profile;
import com.nihilent.model.ProfileAuth;

import com.nihilent.repository.ProfileRepository;
import com.nihilent.repository.StatusRepository;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.slf4j.LoggerFactory;
import com.nihilent.service.ElasticService;
import org.elasticsearch.action.index.IndexRequest;
import org.elasticsearch.action.index.IndexResponse;
import org.elasticsearch.client.RequestOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.*;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/profile-service/v1")
public class ProfileController {

   // private static final Logger LOGGER = (Logger) LoggerFactory.getLogger(ProfileController.class);
    private static final Logger LOGGER = Logger.getLogger(ProfileController.class.getName());
    Gson gson = new Gson();
    FileHandler fileHandler = null;

    private final ElasticService elasticService;
    @Autowired
    ProfileRepository profileRepository;

    @Autowired
    StatusRepository statusRepository;

    public ProfileController(ElasticService elasticService) {
        this.elasticService = elasticService;
    }

    @GetMapping("/add")
    public void add(){
        // Sample Java code to illustrate potential memory leak.
        List<String> list = new ArrayList<>();
        while (true) {
            list.add("Memory Leak Example"); // This will lead to memory consumption if unchecked.
        }

    }
    @PostMapping("/addAPIProfileDetails")
    public Profile addAPIProfileDetails(@RequestBody Profile profile) {
        LOGGER.info("Profile add: {}");
        loggerDetails();

        Profile saveProfile=profileRepository.save(profile);

        String json = gson.toJson(profile);
        LOGGER.info("Profile details:" + json);
        ProfileAuth profileAuth= new ProfileAuth();
        profileAuth.setApiProfileId(saveProfile.getApiProfileId());
        profileAuth.setProfileStatus(saveProfile.getProfileStatus());
        statusRepository.save(profileAuth);
        return saveProfile;
    }

    @CrossOrigin
    @GetMapping("/getAPIProfileDetailsById/{id}")
    public Profile getAPIProfileDetailsById(@PathVariable("id") Long id){
        LOGGER.info("Get Profile details By ID");
//        loggerDetails();
//
//        Profile pf= profileRepository.findById(id).get();
//        String json = gson.toJson(pf);
//        LOGGER.info("Profile details:" + json);
//        LOGGER.warning("Profile added");
//
//        try {
//            String elasticId = elasticService.indexUser(pf);
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }

        LOGGER.info(String.valueOf(profileRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,
                "No profile found"))));
        return profileRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,
                "No profile found"));
    }

    @GetMapping("/getAPIProfileDetails")
    public List<Profile> getAPIProfileDetails() {
        LOGGER.info(" All Profile find");
        return profileRepository.findAll();
    }

    @PutMapping("/updateAPIProfileDetails/{id}")
    public Profile updateAPIProfileDetails (@PathVariable(value="id") Long id, @RequestBody Profile profile) {
        LOGGER.info("Profile update: {}");
        Profile pf= profileRepository.findById(id).get();
        String json = gson.toJson(pf);
        LOGGER.info("Profile details:" + json);
        pf.setApiProfileId(profile.getApiProfileId());
        pf.setCompanyName(profile.getCompanyName());
        pf.setCisNumber(profile.getCisNumber());
        pf.setDcarNumber(profile.getDcarNumber());
        pf.setRegistrationNumber(profile.getRegistrationNumber());
        pf.setProfileStatus(profile.getProfileStatus());
        pf.setPrefix(profile.getPrefix());
        pf.setProfileState(profile.getProfileState());
        pf.setClientType(profile.getClientType());
        pf.setProductType(profile.getProductType());
        pf.setConnectDirectFileType(profile.getConnectDirectFileType());
        pf.setMarketSector(profile.getMarketSector());
        pf.setConnectDirectAdd(profile.getConnectDirectAdd());
        pf.setInsertDate(profile.getInsertDate());
        pf.setUpdateDate(profile.getUpdateDate());
        pf.setCreatedBy(profile.getCreatedBy());
        pf.setModifiedBy(profile.getModifiedBy());
        return profileRepository.save(pf);
    }

    @DeleteMapping("/deleteAPIProfileDetailsById/{id}")
    public Map<String, Boolean> deleteAPIProfileDetailsById(@PathVariable(value="id") Long id) {
        Profile pf = profileRepository.findById(id).get();
        profileRepository.delete(pf);
        Map<String, Boolean> response = new HashMap<>();
        response.put("Profile Deleted", Boolean.TRUE);
        return response;
    }

    @GetMapping("/getAPIProfileDetailsByProfileId/{apiProfileId}")
    public Optional<Profile> getAPIProfileDetailsByProfileId(@PathVariable Long apiProfileId) {
        loggerDetails();
        Optional<Profile> profile = profileRepository.getAPIProfileDetailsByApiProfileId(apiProfileId);
        if (profile.isPresent()) {
            String json = gson.toJson(profile.get());
            LOGGER.info("Profile details:" + json);
        } else {
            LOGGER.info("No Profile found with apiProfileId " +apiProfileId);
        }
        return profile;
    }

    @GetMapping("/getAPIProfileDetailsByCompanyName{companyName}")
    public Optional<Profile> getAPIProfileDetailsByCompanyName(@RequestParam String companyName) {
        Optional<Profile> profile = profileRepository.getAPIProfileDetailsByCompanyName(companyName);
        if (profile.isPresent()) {
            System.out.println(profile.get());
        } else System.out.printf("No Profile found with companyName %d%n", companyName);
        return profile;
    }

    @GetMapping("/getAPIProfileForAuth{profileStatus}")
    public List<Profile> getAPIProfileForAuth(@RequestParam String profileStatus) {
        LOGGER.info(" All Profile find which are pending for authentication");
        return profileRepository.getAPIProfileDetailsByProfileStatus(profileStatus);
    }


    public void loggerDetails(){

        // 'true' for appending logs
        try {
            fileHandler = new FileHandler("application.log", true);

            // Set a simple formatter for the logs
            fileHandler.setFormatter(new SimpleFormatter());

            // Add the FileHandler to the logger
            LOGGER.addHandler(fileHandler);

            // Log messages
            LOGGER.info("This is an INFO log message.");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

//    @GetMapping("/getAccountDetailsByProfileId")
//    public List<Account> getAccountDetailsByProfileId(@RequestParam String apiProfileId) {
//        LOGGER.info(" All Account with given Profile find");
//        return accountRepository.findAll();
//    }

}
