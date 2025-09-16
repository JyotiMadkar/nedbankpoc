package com.nihilent.controller;

import com.nihilent.model.Account;
import com.nihilent.model.AccountAuth;
import com.nihilent.model.Profile;
import com.nihilent.repository.AccountRepository;
import com.nihilent.repository.StatusRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/account-service/v1")
public class AccountController {

    private static final Logger LOGGER = LoggerFactory.getLogger(AccountController.class);

    @Autowired
    AccountRepository accountRepository;

    @Autowired
    StatusRepository statusRepository;

    private RestTemplate restTemplate;

    @Autowired
    public AccountController(RestTemplate restTemplate, AccountRepository accountRepository) {
        this.restTemplate = restTemplate;
        this.accountRepository = accountRepository;
    }

    @PostMapping("/addAPIAccountDetails")
    public Account addAPIAccountDetails (@RequestBody Account account) {
        LOGGER.info("Account add: {}", account);
        Account saveAccount= accountRepository.save(account);

        AccountAuth accountAuth= new AccountAuth();
        accountAuth.setApiProfileId(saveAccount.getApiProfileId());
        accountAuth.setAccountStatus(saveAccount.getAccountStatus());
        statusRepository.save(accountAuth);

        return saveAccount;
    }

    //get the profile details form another microservice
    @GetMapping("/getAPIAccountDetailsById/{id}")
    public ResponseEntity<?> getAPIAccountDetailsById(@PathVariable(value="id") Long id) {
        LOGGER.info("Account find: id={}", id);
        Account account = accountRepository.getAPIAccountDetailsById(id);
        Map<String, Object> response = new HashMap<>();
        if (account==null) {
           // System.out.println(account.get());
            //Account nullUser = Account.builder().id(0).firstName(null).lastName(null).email(null).build();
            response.put("status", HttpStatus.NOT_FOUND.value());
            response.put("data", null);
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } else {
            System.out.printf("No Account found with id %d%n", id);
        }

        ResponseEntity<Profile> responseEntity = restTemplate
                .getForEntity("http://localhost:8084/profile-service/v1/getAPIProfileDetailsByProfileId/" + account.getApiProfileId(),
                        Profile.class);

        Profile profile = responseEntity.getBody();
        response.put("status", HttpStatus.OK.value());
        response.put("profile", profile);
        response.put("data", account);
        return ResponseEntity.ok().body(response);
    }

    @GetMapping("/getAPIAccountDetails")
    public List<Account> getAPIAccountDetails() {
        LOGGER.info("All Account find");
        return accountRepository.findAll();
    }

    @GetMapping("/getAPIAccountDetailsByAPIProfileId/{apiProfileId}")
    public List<Account> getAPIAccountDetailsByAPIProfileId(@PathVariable Long apiProfileId) {

        ResponseEntity<Profile> responseEntity = restTemplate
                .getForEntity("http://localhost:8084/profile-service/v1/getAPIProfileDetailsByProfileId/" + apiProfileId,
                        Profile.class);
        LOGGER.info("All Account find");
        return accountRepository.findAll();
    }

    @PutMapping("/updateAPIAccountDetails/{id}")
    public Account updateAPIAccountDetails (@PathVariable(value="id") Long id, @RequestBody Account account) {
        LOGGER.info("Account update: {}", account);
        Account acc = accountRepository.findById(id).get();
        System.out.println(account.getId());
        acc.setApiProfileId(account.getApiProfileId());
        acc.setAccountName(account.getAccountName());
        acc.setAccountNumber(account.getAccountNumber());
        acc.setAccountStatus(account.getAccountStatus());
        acc.setProductType(account.getProductType());
        acc.setUseFor(account.getUseFor());
        return accountRepository.save(acc);
    }

    @DeleteMapping("/deleteAPIAccountDetailsById/{id}")
    public Map<String, Boolean> deleteAPIAccountDetailsById(@PathVariable(value="id") Long id) {
        Account acc = accountRepository.findById(id).get();
        accountRepository.delete(acc);
        Map<String, Boolean> response = new HashMap<>();
        response.put("Account Deleted", Boolean.TRUE);
        return response;
    }

//    @GetMapping("/getAPIAccountDetailsByProfileId/{apiProfileId}")
//    public Optional<Account> getAPIAccountDetailsByProfileId(@PathVariable Long apiProfileId) {
//        Optional<Account> account = accountRepository.getAPIAccountDetailsByApiProfileId(apiProfileId);
//        if (account.isPresent()) {
//            System.out.println(account.get());
//        } else {
//            System.out.printf("No Account found with apiProfileId %d%n", apiProfileId);
//        }
//        return account;
//    }

    @GetMapping("/getAPIAccountForAuth{accountStatus}")
    public List<Account> getAPIAccountForAuth(@RequestParam String accountStatus) {
        LOGGER.info(" All Account find which are pending for authentication");
        return accountRepository.getAPIAccountDetailsByAccountStatus(accountStatus);
    }

    @PatchMapping("/linkAccountToProfile/{accountNumber}")
    public Account linkAccountToProfile (@PathVariable(value="accountNumber") Long accountNumber, @RequestBody Account acc) {
        LOGGER.info("Account link update");
        Account account = accountRepository.getAPIAccountDetailsByAccountNumber(accountNumber).get();
        account.setApiProfileId(acc.getApiProfileId());
        return accountRepository.save(account);
    }

    @PatchMapping("/linkMultipleAccountToProfile/{apiProfileId}")
    public Map<String, Boolean> linkMultipleAccountToProfile (@PathVariable(value="apiProfileId") Long apiProfileId, @RequestBody List<Account> accounts) {
        LOGGER.info("Account link update");

        List<Account> updatedAccounts = accounts.stream()
                .map(account -> {
//                    Account acc = accountRepository.findById(account.getId()).get();
//                    acc.setAccountName(account.getAccountName());
//                    acc.setAccountNumber(account.getAccountNumber());
//                    acc.setProductType(account.getProductType());
//                    acc.setAccountStatus(account.getAccountStatus());
//                    acc.setUseFor(account.getUseFor());
                    Optional<Account> acc= Optional.of(accountRepository.getAPIAccountDetailsByAccountNumber(account.getAccountNumber()).get());
                    System.out.println(acc.toString());
                    if(acc.isPresent()){
                        account.setApiProfileId(apiProfileId);
                        account.setAccountName(account.getAccountName());
                    account.setAccountNumber(account.getAccountNumber());
                    account.setProductType(account.getProductType());
                    account.setAccountStatus(account.getAccountStatus());
                    account.setUseFor(account.getUseFor());
                    }
                    accountRepository.save(account);
                    return account;
                }).toList();

        Map<String, Boolean> response = new HashMap<>();
        response.put("Account Linked to profile", Boolean.TRUE);
        return response;
    }

}
