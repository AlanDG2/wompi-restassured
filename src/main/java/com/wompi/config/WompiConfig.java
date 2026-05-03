package com.wompi.config;

/**
 * Configuración centralizada de Wompi
 * Maneja las credenciales y URLs del ambiente de pruebas
 */
public class WompiConfig {

    public static String getBaseUrl() {
        return System.getProperty("wompi.base.url",
                "https://api-sandbox.co.uat.wompi.dev/v1");
    }

    public static String getPublicKey() {
        return System.getProperty("wompi.public.key",
                "pub_stagtest_g2u0HQd3ZMh05hsSgTS2lUV8t3s4mOt7");
    }

    public static String getPrivateKey() {
        return System.getProperty("wompi.private.key",
                "prv_stagtest_5i0ZGIGiFcDQifYsXxvsny7Y37tKqFWg");
    }

    public static String getEventsKey() {
        return System.getProperty("wompi.events.key",
                "stagtest_events_2PDUmhMywUkvb1LvxYnayFbmofT7w39N");
    }

    public static String getIntegrityKey() {
        return System.getProperty("wompi.integrity.key",
                "stagtest_integrity_nAIBuqayW70XpUqJS4qf4STYiISd89Fp");
    }

    public static String getRedirectUrl() {
        return System.getProperty("test.redirect.url",
                "https://mitienda.com/pago/confirmacion");
    }

    public static int getTimeout() {
        return Integer.parseInt(System.getProperty("test.timeout", "30000"));
    }
}
