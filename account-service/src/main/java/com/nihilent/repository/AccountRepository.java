package com.nihilent.repository;

import com.nihilent.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> getAPIAccountDetailsByApiProfileId(Long apiProfileId);

    List<Account> getAPIAccountDetailsByAccountStatus(String profileStatus);

    Optional<Account> getAPIAccountDetailsByAccountNumber(Long accountNumber);

    Account getAPIAccountDetailsById(Long id);
}
