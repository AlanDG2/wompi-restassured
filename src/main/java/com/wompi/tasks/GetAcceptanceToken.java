package com.wompi.tasks;

import com.wompi.config.WompiConfig;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Get;

/**
 * Task (Tarea) de alto nivel: Obtener el token de aceptación de Wompi
 * En Screenplay, las Tasks representan acciones de negocio que realiza un Actor
 */
public class GetAcceptanceToken implements Task {

    @Override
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
        return new GetAcceptanceToken();
    }
}
