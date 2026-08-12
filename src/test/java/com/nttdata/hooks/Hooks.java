package com.nttdata.hooks;

import com.nttdata.screens.AppConfigScreen;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks {

    @Before
    public void beforeScenario(Scenario scenario) {
        System.out.println("========================================");
        System.out.println("[Hooks] Iniciando escenario: " + scenario.getName());
        System.out.println("========================================");
    }

    @AfterStep
    public void takeScreenshotAfterStep(Scenario scenario) {
        try {
            if (AppConfigScreen.getDriver() != null) {
                byte[] screenshot = ((TakesScreenshot) AppConfigScreen.getDriver()).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "Evidencia: " + scenario.getName());
            }
        } catch (IllegalStateException e) {

        } catch (Exception e) {
            System.out.println("[Hooks] No se pudo capturar la pantalla: " + e.getMessage());
        }
    }

    @After
    public void afterScenario(Scenario scenario) {
        System.out.println("[Hooks] Escenario '" + scenario.getName() + "' finalizó: " + scenario.getStatus());
    }
}