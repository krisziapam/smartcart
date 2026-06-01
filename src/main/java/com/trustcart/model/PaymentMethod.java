package com.trustcart.model;

public enum PaymentMethod {
    CASH_ON_DELIVERY("Cash on Delivery"),
    GCASH_DEMO("GCash Demo Payment"),
    MAYA_DEMO("Maya Demo Payment"),
    CARD_DEMO("Credit/Debit Card Demo"),
    BANK_TRANSFER_DEMO("Bank Transfer Demo");

    private final String displayName;

    PaymentMethod(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
