package com.nihilent.model;

import jakarta.persistence.*;


@Entity
@Table(name="account")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id", nullable = false)
    private Long id;

//    @ManyToOne
//    @JoinColumn(name = "api_profile_id")
//    private Profile profile;
//

    @Column(name = "api_profile_id", nullable = false)
    private Long apiProfileId;

    @Column(name = "account_number", nullable = false)
    private Long accountNumber;

    @Column(name = "account_name", nullable = false)
    private String accountName;

    @Column(name = "account_status", nullable = false)
    private String accountStatus;

    @Column(name = "product_type", nullable = false)
    private String productType;

    @Column(name = "use_for", nullable = false)
    private String useFor;

    public Account(){
    }

    public Account(Long id, Long apiProfileId, Long accountNumber, String accountName, String accountStatus, String productType, String useFor) {
        this.id = id;
        this.apiProfileId = apiProfileId;
        this.accountNumber = accountNumber;
        this.accountName = accountName;
        this.accountStatus = accountStatus;
        this.productType = productType;
        this.useFor = useFor;
    }

    public Long getId() {
        return id;
    }

    public void setAccountId(Long id) {
        this.id = id;
    }

    public Long getApiProfileId() {
        return apiProfileId;
    }

    public void setApiProfileId(Long apiProfileId) {
        this.apiProfileId = apiProfileId;
    }

    public Long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(Long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getAccountStatus() {
        return accountStatus;
    }

    public void setAccountStatus(String accountStatus) {
        this.accountStatus = accountStatus;
    }

    public String getProductType() {
        return productType;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }

    public String getUseFor() {
        return useFor;
    }

    public void setUseFor(String useFor) {
        this.useFor = useFor;
    }

    @Override
    public String toString() {
        return "Account{" +
                "id=" + id +
                ", apiProfileId=" + apiProfileId +
                ", accountNumber=" + accountNumber +
                ", accountName='" + accountName + '\'' +
                ", accountStatus='" + accountStatus + '\'' +
                ", productType='" + productType + '\'' +
                ", useFor='" + useFor + '\'' +
                '}';
    }
}
