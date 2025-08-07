package com.example.d288.services;

import lombok.Data;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;


public class PurchaseResponse {

    private final String orderTrackingNumber;

    public PurchaseResponse(String orderTrackingNumber) {
        this.orderTrackingNumber = orderTrackingNumber;
    }

    public String getOrderTrackingNumber() {
        return orderTrackingNumber;
    }
}
