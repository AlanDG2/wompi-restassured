package com.wompi.abilities;

import com.wompi.config.WompiConfig;
import io.restassured.specification.RequestSpecification;
import net.serenitybdd.screenplay.Ability;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;

import static io.restassured.RestAssured.given;

/**
 * Ability (Habilidad) que permite a un Actor interactuar con la API de Wompi
 * En Screenplay, las Abilities representan las capacidades que tiene un Actor
 */
public class CallWompiApi implements Ability {

    private final String baseUrl;
    private String acceptanceToken;

    private CallWompiApi(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    /**
     * Factory method para crear la habilidad
     */
    public static CallWompiApi at(String baseUrl) {
        return new CallWompiApi(baseUrl);
    }

    /**
     * Método estático para que un Actor obtenga esta habilidad
     */
    public static CallWompiApi as(Actor actor) {
        return actor.abilityTo(CallWompiApi.class);
    }

    /**
     * Configurar la habilidad CallAnApi de Serenity
     */
    public static Ability toInteractWithWompiApi() {
        return CallAnApi.at(WompiConfig.getBaseUrl());
    }

    /**
     * Obtiene una especificación de request con autenticación
     */
    public RequestSpecification authenticatedRequest() {
        return given()
                .baseUri(baseUrl)
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + WompiConfig.getPrivateKey())
                .log().all();
    }

    /**
     * Obtiene una especificación de request sin autenticación
     */
    public RequestSpecification publicRequest() {
        return given()
                .baseUri(baseUrl)
                .header("Accept", "application/json")
                .log().all();
    }

    /**
     * Guarda el token de aceptación para uso posterior
     */
    public void rememberAcceptanceToken(String token) {
        this.acceptanceToken = token;
    }

    /**
     * Obtiene el token de aceptación guardado
     */
    public String getAcceptanceToken() {
        return acceptanceToken;
    }

    public String getBaseUrl() {
        return baseUrl;
    }

    @Override
    public String toString() {
        return "CallWompiApi at " + baseUrl;
    }
}
