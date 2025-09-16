package com.nihilent.repository;

import com.nihilent.model.Profile;
import com.nihilent.model.ProfileAuth;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StatusRepository extends JpaRepository<ProfileAuth, Long> {
}
