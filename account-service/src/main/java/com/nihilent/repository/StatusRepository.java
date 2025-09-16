package com.nihilent.repository;

import com.nihilent.model.AccountAuth;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StatusRepository extends JpaRepository<AccountAuth, Long> {

}
