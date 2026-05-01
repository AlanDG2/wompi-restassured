package com.wompi.questions;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

/**
 * Questions: Preguntas sobre la respuesta de la API
 * En Screenplay, las Questions permiten al Actor consultar el estado del sistema
 */
public class TheResponse {

    /**
     * Pregunta sobre el código de estado HTTP
     */
    public static Question<Integer> statusCode() {
        return actor -> SerenityRest.lastResponse().getStatusCode();
    }

    /**
     * Pregunta sobre el estado de la transacción
     */
    public static Question<String> transactionStatus() {
        return actor -> SerenityRest.lastResponse().jsonPath().getString("data.status");
    }

    /**
     * Pregunta sobre el ID de la transacción
     */
    public static Question<String> transactionId() {
        return actor -> SerenityRest.lastResponse().jsonPath().getString("data.id");
    }

    /**
     * Pregunta sobre la URL de redirección
     */
    public static Question<String> redirectUrl() {
        return actor -> SerenityRest.lastResponse().jsonPath().getString("data.redirect_url");
    }

    /**
     * Pregunta sobre el monto en centavos
     */
    public static Question<Integer> amountInCents() {
        return actor -> SerenityRest.lastResponse().jsonPath().getInt("data.amount_in_cents");
    }

    /**
     * Pregunta sobre la referencia de la transacción
     */
    public static Question<String> reference() {
        return actor -> SerenityRest.lastResponse().jsonPath().getString("data.reference");
    }

    /**
     * Pregunta sobre la existencia de un campo específico
     */
    public static Question<Boolean> hasField(String fieldPath) {
        return actor -> {
            Object value = SerenityRest.lastResponse().jsonPath().get("data." + fieldPath);
            return value != null;
        };
    }

    /**
     * Pregunta sobre el cuerpo completo de la respuesta
     */
    public static Question<String> body() {
        return actor -> SerenityRest.lastResponse().getBody().asString();
    }

    /**
     * Pregunta sobre el token de aceptación
     */
    public static Question<String> acceptanceToken() {
        return actor -> SerenityRest.lastResponse().jsonPath()
                .getString("data.presigned_acceptance.acceptance_token");
    }

    /**
     * Pregunta sobre el tipo de método de pago
     */
    public static Question<String> paymentMethodType() {
        return actor -> SerenityRest.lastResponse().jsonPath()
                .getString("data.payment_method_type");
    }

    /**
     * Pregunta sobre la moneda
     */
    public static Question<String> currency() {
        return actor -> SerenityRest.lastResponse().jsonPath().getString("data.currency");
    }
}
