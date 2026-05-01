package com.wompi.config;

import net.serenitybdd.core.environment.EnvironmentSpecificConfiguration;
import net.thucydides.core.util.EnvironmentVariables;
import net.thucydides.core.util.SystemEnvironmentVariables;

/**
 * Configuración centralizada de Wompi
 * Maneja las credenciales y URLs del ambiente de pruebas
 */
public class WompiConfig {

    private static final EnvironmentVariables environmentVariables = SystemEnvironmentVariables.createEnvironmentVariables();

    public static String getBaseUrl() {
        return EnvironmentSpecificConfiguration.from(environmentVariables)
                .getOptionalProperty("wompi.base.url")
                .orElse("https://api-sandbox.co.uat.wompi.dev/v1");
    }

    public static String getPublicKey() {
        return EnvironmentSpecificConfiguration.from(environmentVariables)
                .getOptionalProperty("wompi.public.key")
                .orElse("pub_stagtest_g2u0HQd3ZMh05hsSgTS2lUV8t3s4mOt7");
    }

    public static String getPrivateKey() {
        return EnvironmentSpecificConfiguration.from(environmentVariables)
                .getOptionalProperty("wompi.private.key")
                .orElse("prv_stagtest_5i0ZGIGiFcDQifYsXxvsny7Y37tKqFWg");
    }

    public static String getEventsKey() {
        return EnvironmentSpecificConfiguration.from(environmentVariables)
                .getOptionalProperty("wompi.events.key")
                .orElse("stagtest_events_2PDUmhMywUkvb1LvxYnayFbmofT7w39N");
    }

    public static String getIntegrityKey() {
        return EnvironmentSpecificConfiguration.from(environmentVariables)
                .getOptionalProperty("wompi.integrity.key")
                .orElse("stagtest_integrity_nAIBuqayW70XpUqJS4qf4STYiISd89Fp");
    }

    public static String getRedirectUrl() {
        return EnvironmentSpecificConfiguration.from(environmentVariables)
                .getOptionalProperty("test.redirect.url")
                .orElse("https://mitienda.com/pago/confirmacion");
    }

    public static int getTimeout() {
        return Integer.parseInt(EnvironmentSpecificConfiguration.from(environmentVariables)
                .getOptionalProperty("test.timeout")
                .orElse("30000"));
    }
}
