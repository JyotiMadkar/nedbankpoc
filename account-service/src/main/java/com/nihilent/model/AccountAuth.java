package com.nihilent.model;

import jakarta.persistence.*;

@Entity
@Table(name="accountauth")
public class AccountAuth {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name="id")
    private Long id;

    @Column(name = "api_profile_id", nullable = false)
    private Long apiProfileId;

    @Column(name = "account_status", nullable = false)
    private String accountStatus;

    public AccountAuth() {
    }

    public AccountAuth(Long id, Long apiProfileId, String accountStatus) {
        this.id = id;
        this.apiProfileId = apiProfileId;
        this.accountStatus = accountStatus;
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

    public String getAccountStatus() {
        return accountStatus;
    }

    public void setAccountStatus(String accountStatus) {
        this.accountStatus = accountStatus;
    }

    @Override
    public String toString() {
        return "ProfileAuth{" +
                "id=" + id +
                ", apiProfileId=" + apiProfileId +
                ", accountStatus='" + accountStatus + '}';
    }
}
