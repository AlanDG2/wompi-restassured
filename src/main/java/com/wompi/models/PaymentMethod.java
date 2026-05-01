package com.wompi.models;

import com.google.gson.annotations.SerializedName;

/**
 * Modelo que representa un método de pago en Wompi
 */
public class PaymentMethod {
    private String type;

    @SerializedName("phone_number")
    private String phoneNumber;

    // Constructor vacío para serialización
    public PaymentMethod() {
    }

    private PaymentMethod(String type, String phoneNumber) {
        this.type = type;
        this.phoneNumber = phoneNumber;
    }

    // Factory methods
    public static PaymentMethod nequi(String phoneNumber) {
        return new PaymentMethod("NEQUI", phoneNumber);
    }

    public static PaymentMethod emptyNequi() {
        return new PaymentMethod("NEQUI", "");
    }

    public static PaymentMethod invalidPhoneNequi() {
        return new PaymentMethod("NEQUI", "123");
    }

    // Getters y Setters
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String toString() {
        return "PaymentMethod{" +
                "type='" + type + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';
    }
}
