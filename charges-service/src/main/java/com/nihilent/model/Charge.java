package com.nihilent.model;

import jakarta.persistence.*;

@Entity
@Table(name="charge")
public class Charge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "api_profile_id")
    private Long apiProfileId;

    @Column(name = "charge_account")
    private Long chargeAccount;

    @Column(name = "billing_cycle")
    private Long billingCycle;

    @Column(name = "email1")
    private String email1;

    @Column(name = "email2")
    private String email2;

    @Column(name = "email3")
    private String email3;

    public Charge() {
    }

    public Charge(Long id, Long apiProfileId, Long chargeAccount, Long billingCycle, String email1, String email2, String email3) {
        this.id = id;
        this.apiProfileId = apiProfileId;
        this.chargeAccount = chargeAccount;
        this.billingCycle = billingCycle;
        this.email1 = email1;
        this.email2 = email2;
        this.email3 = email3;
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

    public Long getChargeAccount() {
        return chargeAccount;
    }

    public void setChargeAccount(Long chargeAccount) {
        this.chargeAccount = chargeAccount;
    }

    public Long getBillingCycle() {
        return billingCycle;
    }

    public void setBillingCycle(Long billingCycle) {
        this.billingCycle = billingCycle;
    }

    public String getEmail1() {
        return email1;
    }

    public void setEmail1(String email1) {
        this.email1 = email1;
    }

    public String getEmail2() {
        return email2;
    }

    public void setEmail2(String email2) {
        this.email2 = email2;
    }

    public String getEmail3() {
        return email3;
    }

    public void setEmail3(String email3) {
        this.email3 = email3;
    }


    @Override
    public String toString() {
        return "Charge{" +
                "id=" + id +
                ", apiProfileId=" + apiProfileId +
                ", chargeAccount=" + chargeAccount +
                ", billingCycle=" + billingCycle +
                ", email1='" + email1 + '\'' +
                ", email2='" + email2 + '\'' +
                ", email3='" + email3 + '\'' +
                '}';
    }
}
