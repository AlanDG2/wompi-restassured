package com.wompi.tasks;

import com.wompi.config.WompiConfig;
import io.restassured.response.Response;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Get;
import net.thucydides.core.annotations.Step;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Task (Tarea) de alto nivel: Obtener el token de aceptación de Wompi
 * En Screenplay, las Tasks representan acciones de negocio que realiza un Actor
 */
public class GetAcceptanceToken implements Task {

    @Override
    @Step("{0} obtiene el token de aceptación de Wompi")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Get.resource("/merchants/" + WompiConfig.getPublicKey())
                        .with(request -> request
                                .header("Accept", "application/json")
                        )
        );
    }

    /**
     * Factory method para crear la Task de manera fluida
     */
    public static GetAcceptanceToken fromWompi() {
        return instrumented(GetAcceptanceToken.class);
    }
}
