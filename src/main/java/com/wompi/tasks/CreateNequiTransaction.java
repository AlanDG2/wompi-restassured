package com.wompi.tasks;

import com.wompi.config.WompiConfig;
import com.wompi.models.TransactionRequest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Post;
import net.thucydides.core.annotations.Step;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Task: Crear una transacción de pago con Nequi
 * Encapsula toda la lógica de negocio para crear una transacción
 */
public class CreateNequiTransaction implements Task {

    private final String acceptanceToken;
    private final Integer amountInPesos;
    private final String customerEmail;
    private final String phoneNumber;
    private final String reference;

    private CreateNequiTransaction(String acceptanceToken, Integer amountInPesos,
                                   String customerEmail, String phoneNumber, String reference) {
        this.acceptanceToken = acceptanceToken;
        this.amountInPesos = amountInPesos;
        this.customerEmail = customerEmail;
        this.phoneNumber = phoneNumber;
        this.reference = reference;
    }

    @Override
    @Step("{0} crea una transacción Nequi por #amountInPesos pesos")
    public <T extends Actor> void performAs(T actor) {
        TransactionRequest transaction = TransactionRequest.builder()
                .withAcceptanceToken(acceptanceToken)
                .withAmountInPesos(amountInPesos)
                .withCustomerEmail(customerEmail)
                .withNequiPayment(phoneNumber)
                .withRedirectUrl(WompiConfig.getRedirectUrl())
                .withReference(reference != null ? reference : "TEST_NEQUI_" + System.currentTimeMillis())
                .build();

        actor.attemptsTo(
                Post.to("/transactions")
                        .with(request -> request
                                .header("Content-Type", "application/json")
                                .header("Authorization", "Bearer " + WompiConfig.getPrivateKey())
                                .body(transaction)
                        )
        );
    }

    /**
     * Builder fluido para crear la Task
     */
    public static Builder with() {
        return new Builder();
    }

    public static class Builder {
        private String acceptanceToken;
        private Integer amountInPesos;
        private String customerEmail;
        private String phoneNumber;
        private String reference;

        public Builder acceptanceToken(String acceptanceToken) {
            this.acceptanceToken = acceptanceToken;
            return this;
        }

        public Builder amount(Integer amountInPesos) {
            this.amountInPesos = amountInPesos;
            return this;
        }

        public Builder email(String customerEmail) {
            this.customerEmail = customerEmail;
            return this;
        }

        public Builder phone(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }

        public Builder reference(String reference) {
            this.reference = reference;
            return this;
        }

        public CreateNequiTransaction please() {
            return instrumented(CreateNequiTransaction.class,
                    acceptanceToken, amountInPesos, customerEmail, phoneNumber, reference);
        }
    }
}
