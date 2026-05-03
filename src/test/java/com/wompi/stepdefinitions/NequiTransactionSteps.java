package com.wompi.stepdefinitions;

import com.wompi.questions.TheResponse;
import com.wompi.tasks.CreateNequiTransaction;
import com.wompi.tasks.CreateTransactionWithoutToken;
import com.wompi.tasks.GetAcceptanceToken;
import io.cucumber.java.Before;
import io.cucumber.java.es.*;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import com.wompi.config.WompiConfig;

import static net.serenitybdd.screenplay.GivenWhenThen.*;
import static net.serenitybdd.screenplay.rest.questions.ResponseConsequence.seeThatResponse;
import static org.hamcrest.Matchers.*;

/**
 * Step Definitions usando Screenplay Pattern
 * Los steps orquestan las interacciones del Actor con el sistema
 */
public class NequiTransactionSteps {

    private Actor comercio;
    private String acceptanceToken;
    private String customerEmail;
    private Integer amountInPesos;
    private String phoneNumber;
    private String reference;

    @Before
    public void setUp() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Dado("que el sistema está configurado con las credenciales de prueba de Wompi")
    public void queElSistemaEstaConfigurado() {
        // Inicializar el Actor con la habilidad de llamar a la API
        comercio = OnStage.theActorCalled("Comercio Afiliado");
        comercio.whoCan(CallAnApi.at(WompiConfig.getBaseUrl()));
    }

    @Y("el token de aceptación ha sido obtenido correctamente")
    public void elTokenDeAceptacionHaSidoObtenido() {
        comercio.attemptsTo(
                GetAcceptanceToken.fromWompi()
        );

        // Validar que la respuesta fue exitosa
        comercio.should(
                seeThatResponse("El token debe obtenerse exitosamente",
                        response -> response.statusCode(200))
        );

        // Extraer y guardar el token
        acceptanceToken = TheResponse.acceptanceToken().answeredBy(comercio);
    }

    @Dado("un cliente con email {string}")
    public void unClienteConEmail(String email) {
        this.customerEmail = email;
    }

    @Y("un monto de {int} pesos colombianos")
    public void unMontoDePesos(Integer amount) {
        this.amountInPesos = amount;
    }

    @Y("un número de teléfono Nequi {string}")
    public void unNumeroDetelefonoNequi(String phone) {
        this.phoneNumber = phone;
    }

    @Y("una referencia de transacción {string}")
    public void unaReferenciaDeTransaccion(String ref) {
        this.reference = ref;
    }

    @Y("un número de teléfono Nequi vacío")
    public void unNumeroDetelefonoNequiVacio() {
        this.phoneNumber = "";
    }

    @Cuando("se crea una transacción con método de pago Nequi")
    public void seCreаUnaTransaccionConMetodoDePagoNequi() {
        comercio.attemptsTo(
                CreateNequiTransaction.with()
                        .acceptanceToken(acceptanceToken)
                        .amount(amountInPesos)
                        .email(customerEmail)
                        .phone(phoneNumber)
                        .reference(reference)
                        .please()
        );
    }

    @Cuando("se intenta crear una transacción sin token de aceptación")
    public void seIntentaCrearUnaTransaccionSinTokenDeAceptacion() {
        comercio.attemptsTo(
                CreateTransactionWithoutToken.withDetails(amountInPesos, customerEmail, phoneNumber)
        );
    }

    @Cuando("se intenta crear una transacción sin email de cliente")
    public void seIntentaCrearUnaTransaccionSinEmailDeCliente() {
        comercio.attemptsTo(
                CreateNequiTransaction.with()
                        .acceptanceToken(acceptanceToken)
                        .amount(amountInPesos)
                        .email(null)
                        .phone(phoneNumber)
                        .please()
        );
    }

    @Cuando("se intenta crear una transacción sin especificar método de pago")
    public void seIntentaCrearUnaTransaccionSinEspecificarMetodoDePago() {
        comercio.attemptsTo(
                CreateNequiTransaction.with()
                        .acceptanceToken(acceptanceToken)
                        .amount(amountInPesos)
                        .email(customerEmail)
                        .phone(null)
                        .please()
        );
    }

    @Entonces("la transacción debe ser creada exitosamente")
    public void laTransaccionDebeSerCreadaExitosamente() {
        comercio.should(
                seeThatResponse("La transacción debe crearse con código 201 o 200",
                        response -> response.statusCode(anyOf(is(201), is(200))))
        );
    }

    @Y("el código de respuesta HTTP debe ser {int}")
    public void elCodigoDeRespuestaHTTPDebeSer(Integer expectedCode) {
        comercio.should(
                seeThatResponse("El código HTTP debe ser " + expectedCode,
                        response -> response.statusCode(expectedCode))
        );
    }

    @Y("el estado de la transacción debe ser {string}")
    public void elEstadoDeLaTransaccionDebeSer(String expectedStatus) {
        comercio.should(
                seeThat("El estado de la transacción",
                        TheResponse.transactionStatus(),
                        equalTo(expectedStatus))
        );
    }

    @Y("se debe recibir un ID de transacción válido")
    public void seDebeRecibirUnIDDeTransaccionValido() {
        comercio.should(
                seeThat("El ID de transacción no debe ser nulo",
                        TheResponse.transactionId(),
                        notNullValue()),
                seeThat("El ID de transacción no debe estar vacío",
                        TheResponse.transactionId(),
                        not(emptyString()))
        );
    }

    @Y("la respuesta debe incluir una URL de redirección válida")
    public void laRespuestaDebeIncluirUnaURLDeRedireccionValida() {
        comercio.should(
                seeThat("La URL de redirección no debe ser nula",
                        TheResponse.redirectUrl(),
                        notNullValue()),
                seeThat("La URL debe comenzar con http",
                        TheResponse.redirectUrl(),
                        startsWith("http"))
        );
    }

    @Y("el monto de la transacción debe ser {int} centavos")
    public void elMontoDeLaTransaccionDebeSer(Integer expectedAmount) {
        comercio.should(
                seeThat("El monto debe ser " + expectedAmount + " centavos",
                        TheResponse.amountInCents(),
                        equalTo(expectedAmount))
        );
    }

    @Y("la referencia en la respuesta debe coincidir con {string}")
    public void laReferenciaEnLaRespuestaDebeCoincidirCon(String expectedReference) {
        comercio.should(
                seeThat("La referencia debe coincidir",
                        TheResponse.reference(),
                        equalTo(expectedReference))
        );
    }

    @Y("la respuesta debe contener el campo {string}")
    public void laRespuestaDebeContenerElCampo(String fieldName) {
        comercio.should(
                seeThat("El campo '" + fieldName + "' debe existir",
                        TheResponse.hasField(fieldName),
                        is(true))
        );
    }

    @Entonces("la transacción debe fallar")
    public void laTransaccionDebeFallar() {
        comercio.should(
                seeThatResponse("Debe retornar un error (código >= 400)",
                        response -> response.statusCode(greaterThanOrEqualTo(400)))
        );
    }

    @Y("se debe recibir un código de error HTTP {int} o {int}")
    public void seDebeRecibirUnCodigoDeErrorHTTP(Integer code1, Integer code2) {
        comercio.should(
                seeThatResponse("El código debe ser " + code1 + " o " + code2,
                        response -> response.statusCode(anyOf(is(code1), is(code2))))
        );
    }

    @Entonces("la transacción debe ser rechazada")
    public void laTransaccionDebeSerRechazada() {
        comercio.should(
                seeThatResponse("La transacción debe ser rechazada",
                        response -> response.statusCode(greaterThanOrEqualTo(400)))
        );
    }

    @Y("se debe recibir un mensaje indicando que el monto es inválido")
    public void seDebeRecibirUnMensajeIndicandoQueElMontoEsInvalido() {
        comercio.should(
                seeThat("El mensaje debe indicar error de monto",
                        TheResponse.body(),
                        anyOf(
                                containsStringIgnoringCase("amount"),
                                containsStringIgnoringCase("monto"),
                                containsStringIgnoringCase("invalid")
                        ))
        );
    }

    @Y("la respuesta debe contener información del error")
    public void laRespuestaDebeContenerInformacionDelError() {
        comercio.should(
                seeThatResponse("La respuesta debe contener un body con información del error",
                        response -> response.body(notNullValue()))
        );
    }

    @Y("se debe recibir un error de validación de email")
    public void seDebeRecibirUnErrorDeValidacionDeEmail() {
        comercio.should(
                seeThat("El mensaje debe indicar error de email",
                        TheResponse.body(),
                        anyOf(
                                containsStringIgnoringCase("email"),
                                containsStringIgnoringCase("mail"),
                                containsStringIgnoringCase("invalid")
                        ))
        );
    }

    @Y("se debe indicar que el número de teléfono es requerido")
    public void seDebeIndicarQueElNumeroDeTelefonoEsRequerido() {
        comercio.should(
                seeThat("El mensaje debe indicar que el teléfono es requerido",
                        TheResponse.body(),
                        anyOf(
                                containsStringIgnoringCase("phone"),
                                containsStringIgnoringCase("teléfono"),
                                containsStringIgnoringCase("required")
                        ))
        );
    }

    @Y("se debe recibir un error indicando formato de teléfono inválido")
    public void seDebeRecibirUnErrorIndicandoFormatoDeTelefonoInvalido() {
        comercio.should(
                seeThat("El mensaje debe indicar error de formato de teléfono",
                        TheResponse.body(),
                        anyOf(
                                containsStringIgnoringCase("phone"),
                                containsStringIgnoringCase("teléfono"),
                                containsStringIgnoringCase("format"),
                                containsStringIgnoringCase("invalid")
                        ))
        );
    }

    @Y("se debe recibir un mensaje indicando que el email es requerido")
    public void seDebeRecibirUnMensajeIndicandoQueElEmailEsRequerido() {
        comercio.should(
                seeThat("El mensaje debe indicar que el email es requerido",
                        TheResponse.body(),
                        anyOf(
                                containsStringIgnoringCase("email"),
                                containsStringIgnoringCase("required"),
                                containsStringIgnoringCase("requerido")
                        ))
        );
    }

    @Y("se debe indicar que el método de pago es requerido")
    public void seDebeIndicarQueElMetodoDePagoEsRequerido() {
        comercio.should(
                seeThat("El mensaje debe indicar que el método de pago es requerido",
                        TheResponse.body(),
                        anyOf(
                                containsStringIgnoringCase("payment"),
                                containsStringIgnoringCase("método"),
                                containsStringIgnoringCase("required")
                        ))
        );
    }
}
