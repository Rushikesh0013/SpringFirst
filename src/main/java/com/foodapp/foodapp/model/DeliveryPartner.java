package com.foodapp.foodapp.model;

public class DeliveryPartner {
    private String partnerName;

    public String getPartnerName() {
        return partnerName;
    }

    public void setPartnerName(String partnerName) {
        this.partnerName = partnerName;
    }

    public DeliveryPartner(String partnerName) {
        this.partnerName = partnerName;
    }
}
