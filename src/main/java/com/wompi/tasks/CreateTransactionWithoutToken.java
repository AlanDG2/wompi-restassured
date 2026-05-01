package com.wompi.tasks;

import com.wompi.config.WompiConfig;
import com.wompi.models.TransactionRequest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Post;
import net.thucydides.core.annotations.Step;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Task: Crear una transacción SIN token de aceptación (caso de error)
 */
public class CreateTransactionWithoutToken implements Task {

    private final Integer amountInPesos;
    private final String customerEmail;
    private final String phoneNumber;

    private CreateTransactionWithoutToken(Integer amountInPesos, String customerEmail, String phoneNumber) {
        this.amountInPesos = amountInPesos;
        this.customerEmail = customerEmail;
        this.phoneNumber = phoneNumber;
    }

    @Override
    @Step("{0} intenta crear una transacción sin token de aceptación")
    public <T extends Actor> void performAs(T actor) {
        // Crear transacción sin acceptance_token
        TransactionRequest transaction = TransactionRequest.builder()
                .withAmountInPesos(amountInPesos)
                .withCustomerEmail(customerEmail)
                .withNequiPayment(phoneNumber)
                .withRedirectUrl(WompiConfig.getRedirectUrl())
                .withReference("TEST_NO_TOKEN_" + System.currentTimeMillis())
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

    public static CreateTransactionWithoutToken withAmount(Integer amountInPesos) {
        return instrumented(CreateTransactionWithoutToken.class, amountInPesos, "test@test.com", "3001234567");
    }

    public static CreateTransactionWithoutToken withDetails(Integer amountInPesos, String email, String phone) {
        return instrumented(CreateTransactionWithoutToken.class, amountInPesos, email, phone);
    }
}
