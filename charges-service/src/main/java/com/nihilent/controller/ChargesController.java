package com.nihilent.controller;

import com.nihilent.model.Charge;
import com.nihilent.repository.ChargesRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/charges-service/v1")
public class ChargesController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ChargesController.class);

    @Autowired
    ChargesRepository chargesRepository;

    @PostMapping("/addAPIChargeDetails ")
    public Charge addAPIChargeDetails (@RequestBody Charge charge) {
        LOGGER.info("Charges add: {}", charge);
        return chargesRepository.save(charge);
    }

    @GetMapping("/getAPIChargeDetailsById/{id}")
    public Optional<Charge> getAPIChargeDetailsById(@PathVariable(value="id") Long id) {
        LOGGER.info("Charge find: id={}", id);
        Optional <Charge> charges = chargesRepository.findById(id);

        if (charges.isPresent()) {
            System.out.println(charges.get());
        } else {
            System.out.printf("No Charges found with id %d%n", id);
        }
        return charges;
    }

    @GetMapping("/getAPIChargeDetails")
    public List<Charge> getAPIChargeDetails() {
        LOGGER.info("All Charges find");
        return chargesRepository.findAll();
    }

    @PutMapping("/updateAPIChargeDetails/{id}")
    public Charge updateAPIChargeDetails (@PathVariable(value="id") Long id, @RequestBody Charge charge) {
        Charge ch=chargesRepository.findById(id).get();
        ch.setApiProfileId(charge.getApiProfileId());
        ch.setChargeAccount(charge.getChargeAccount());
        ch.setBillingCycle(charge.getBillingCycle());
        ch.setEmail1(charge.getEmail1());
        ch.setEmail2(charge.getEmail2());
        ch.setEmail3(charge.getEmail3());
        LOGGER.info("Charges update: {}", charge);
        return chargesRepository.save(ch);
    }

    @DeleteMapping("/deleteAPIChargeDetailsById/{id}")
    public Map<String, Boolean> deleteAPIChargeDetailsById(@PathVariable(value="id") Long id) {
        Charge ch = chargesRepository.findById(id).get();
        chargesRepository.delete(ch);
        Map<String, Boolean> response = new HashMap<>();
        response.put("Charge Deleted", Boolean.TRUE);
        return response;
    }

}
