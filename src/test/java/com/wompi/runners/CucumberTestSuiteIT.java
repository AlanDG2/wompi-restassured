package com.wompi.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

/**
 * Test Runner para ejecutar escenarios Cucumber con Serenity BDD
 * Utiliza el patrón Screenplay para interacciones con la API
 */
@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.wompi.stepdefinitions",
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber.html",
                "json:target/cucumber-reports/cucumber.json",
                "junit:target/cucumber-reports/cucumber.xml"
        },
        tags = "not @ignore",
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class CucumberTestSuiteIT {
    // Esta clase sirve como punto de entrada para JUnit
    // No requiere implementación adicional
}
