package com.nihilent.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;

@Entity
@Table(name="profile")
public class Profile {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name="id")
    private Long id;

//    @OneToMany(mappedBy = "profile", cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<Account> accounts = new ArrayList<>();

    @Column(name = "api_profile_id", nullable = false)
    private Long apiProfileId;

    @Column(name = "company_name", nullable = false)
    private String companyName;

    @Column(name = "cis_number", nullable = false)
    private Long cisNumber;

    @Column(name = "dcar_number", nullable = false)
    private Long dcarNumber;

    @Column(name = "registration_number", nullable = false)
    private Long registrationNumber;

    @Column(name = "profile_status")
    private String profileStatus;

    @Column(name = "prefix")
    private String prefix;

    @Column(name = "profile_state")
    private String profileState;

    @Column(name = "client_type")
    private String clientType;

    @Column(name = "product_type")
    private String productType;

    @Column(name = "connect_direct_file_type")
    private String connectDirectFileType;

    @Column(name = "market_sector")
    private String marketSector;

    @Column(name = "connect_direct_add")
    private String connectDirectAdd;

    @Column(name = "insert_date")
    private String insertDate;


    @Column(name = "update_date")
    private String updateDate;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "modified_by")
    private String modifiedBy;

    public Profile() {
    }

    public Profile(Long id, Long apiProfileId, String companyName, Long cisNumber, Long dcarNumber, Long registrationNumber, String profileStatus, String prefix, String profileState, String clientType, String productType, String connectDirectFileType, String marketSector, String connectDirectAdd, String insertDate, String updateDate, String createdBy, String modifiedBy) {
        this.id = id;
        this.apiProfileId = apiProfileId;
        this.companyName = companyName;
        this.cisNumber = cisNumber;
        this.dcarNumber = dcarNumber;
        this.registrationNumber = registrationNumber;
        this.profileStatus = profileStatus;
        this.prefix = prefix;
        this.profileState = profileState;
        this.clientType = clientType;
        this.productType = productType;
        this.connectDirectFileType = connectDirectFileType;
        this.marketSector = marketSector;
        this.connectDirectAdd = connectDirectAdd;
        this.insertDate = insertDate;
        this.updateDate = updateDate;
        this.createdBy = createdBy;
        this.modifiedBy = modifiedBy;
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

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public Long getCisNumber() {
        return cisNumber;
    }

    public void setCisNumber(Long cisNumber) {
        this.cisNumber = cisNumber;
    }

    public Long getDcarNumber() {
        return dcarNumber;
    }

    public void setDcarNumber(Long dcarNumber) {
        this.dcarNumber = dcarNumber;
    }

    public Long getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(Long registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public String getProfileStatus() {
        return profileStatus;
    }

    public void setProfileStatus(String profileStatus) {
        this.profileStatus = profileStatus;
    }

    public String getPrefix() {
        return prefix;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }

    public String getProfileState() {
        return profileState;
    }

    public void setProfileState(String profileState) {
        this.profileState = profileState;
    }

    public String getClientType() {
        return clientType;
    }

    public void setClientType(String clientType) {
        this.clientType = clientType;
    }

    public String getConnectDirectFileType() {
        return connectDirectFileType;
    }

    public void setConnectDirectFileType(String connectDirectFileType) {
        this.connectDirectFileType = connectDirectFileType;
    }

    public String getMarketSector() {
        return marketSector;
    }

    public void setMarketSector(String marketSector) {
        this.marketSector = marketSector;
    }

    public String getConnectDirectAdd() {
        return connectDirectAdd;
    }

    public void setConnectDirectAdd(String connectDirectAdd) {
        this.connectDirectAdd = connectDirectAdd;
    }

    public String getInsertDate() {
        return insertDate;
    }

    public String getUpdateDate() {
        return updateDate;
    }

    public void setInsertDate(String insertDate) {
        this.insertDate = insertDate;
    }

    public void setUpdateDate(String updateDate) {
        this.updateDate = updateDate;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getModifiedBy() {
        return modifiedBy;
    }

    public void setModifiedBy(String modifiedBy) {
        this.modifiedBy = modifiedBy;
    }

    public String getProductType() {
        return productType;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }
}