package com.nihilent.model;

import jakarta.persistence.*;

@Entity
@Table(name="profileauth")
public class ProfileAuth {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name="id")
    private Long id;

    @Column(name = "api_profile_id", nullable = false)
    private Long apiProfileId;

    @Column(name = "profile_status", nullable = false)
    private String profileStatus;

    public ProfileAuth() {
    }

    public ProfileAuth(Long id, Long apiProfileId, String profileStatus) {
        this.id = id;
        this.apiProfileId = apiProfileId;
        this.profileStatus = profileStatus;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getApiProfileId() {
        return apiProfileId;
    }

    public void setApiProfileId(Long apiProfileId) {
        this.apiProfileId = apiProfileId;
    }

    public String getProfileStatus() {
        return profileStatus;
    }

    public void setProfileStatus(String profileStatus) {
        this.profileStatus = profileStatus;
    }

    @Override
    public String toString() {
        return "ProfileAuth{" +
                "id=" + id +
                ", apiProfileId=" + apiProfileId +
                ", profileStatus='" + profileStatus + '}';
    }
}
