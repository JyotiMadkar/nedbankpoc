package com.nihilent.repository;

import com.nihilent.model.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProfileRepository extends JpaRepository<Profile, Long> {

    Optional<Profile> getAPIProfileDetailsByApiProfileId(Long apiProfileId);

    Optional<Profile> getAPIProfileDetailsByCompanyName(String apiProfileId);

    List<Profile> getAPIProfileDetailsByProfileStatus(String profileStatus);

}
