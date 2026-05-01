package com.wompi.models;

import com.google.gson.annotations.SerializedName;

/**
 * Modelo que representa una solicitud de transacción en Wompi
 * Utiliza el patrón Builder para construcción fluida
 */
public class TransactionRequest {

    @SerializedName("acceptance_token")
    private String acceptanceToken;

    @SerializedName("amount_in_cents")
    private Integer amountInCents;

    private String currency;

    @SerializedName("customer_email")
    private String customerEmail;

    @SerializedName("payment_method")
    private PaymentMethod paymentMethod;

    @SerializedName("redirect_url")
    private String redirectUrl;

    private String reference;

    // Constructor privado para forzar uso del Builder
    private TransactionRequest() {
    }

    // Getters
    public String getAcceptanceToken() {
        return acceptanceToken;
    }

    public Integer getAmountInCents() {
        return amountInCents;
    }

    public String getCurrency() {
        return currency;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public String getRedirectUrl() {
        return redirectUrl;
    }

    public String getReference() {
        return reference;
    }

    /**
     * Builder para construir TransactionRequest de manera fluida
     */
    public static class Builder {
        private final TransactionRequest transaction;

        public Builder() {
            transaction = new TransactionRequest();
            transaction.currency = "COP"; // Por defecto COP
        }

        public Builder withAcceptanceToken(String acceptanceToken) {
            transaction.acceptanceToken = acceptanceToken;
            return this;
        }

        public Builder withAmountInCents(Integer amountInCents) {
            transaction.amountInCents = amountInCents;
            return this;
        }

        public Builder withAmountInPesos(Integer amountInPesos) {
            transaction.amountInCents = amountInPesos * 100;
            return this;
        }

        public Builder withCurrency(String currency) {
            transaction.currency = currency;
            return this;
        }

        public Builder withCustomerEmail(String customerEmail) {
            transaction.customerEmail = customerEmail;
            return this;
        }

        public Builder withPaymentMethod(PaymentMethod paymentMethod) {
            transaction.paymentMethod = paymentMethod;
            return this;
        }

        public Builder withNequiPayment(String phoneNumber) {
            transaction.paymentMethod = PaymentMethod.nequi(phoneNumber);
            return this;
        }

        public Builder withRedirectUrl(String redirectUrl) {
            transaction.redirectUrl = redirectUrl;
            return this;
        }

        public Builder withReference(String reference) {
            transaction.reference = reference;
            return this;
        }

        public TransactionRequest build() {
            return transaction;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    @Override
    public String toString() {
        return "TransactionRequest{" +
                "acceptanceToken='" + (acceptanceToken != null ? acceptanceToken.substring(0, Math.min(20, acceptanceToken.length())) + "..." : "null") + '\'' +
                ", amountInCents=" + amountInCents +
                ", currency='" + currency + '\'' +
                ", customerEmail='" + customerEmail + '\'' +
                ", paymentMethod=" + paymentMethod +
                ", redirectUrl='" + redirectUrl + '\'' +
                ", reference='" + reference + '\'' +
                '}';
    }
}
