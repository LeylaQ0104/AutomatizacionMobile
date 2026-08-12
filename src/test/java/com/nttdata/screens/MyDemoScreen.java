package com.nttdata.screens;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.nttdata.screens.AppConfigScreen.getDriver;

public class MyDemoScreen {

    private WebDriverWait getWait() {
        return new WebDriverWait(getDriver(), Duration.ofSeconds(5));
    }

    public boolean isGalleryLoaded() {
        System.out.println("[MyDemoScreen] Validando que la galería de productos esté visible...");
        String appPackage = "com.saucelabs.mydemoapp.android";
        try {
            getDriver().activateApp(appPackage);
        } catch (Exception e) {
            System.out.println("[MyDemoScreen] Reactivando la aplicación...");
        }

        try {
            WebElement titleProducts = getWait().until(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.widget.TextView[@text='Products']"))
            );
            return titleProducts.isDisplayed();
        } catch (Exception e) {
            System.out.println("[MyDemoScreen] No se detectó 'Products'. Intentando regresar a la vista principal...");
            getDriver().navigate().back();

            WebElement titleProducts = new WebDriverWait(getDriver(), Duration.ofSeconds(10)).until(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.widget.TextView[@text='Products']"))
            );
            return titleProducts.isDisplayed();
        }
    }

    public void selectProduct(String productName) {
        System.out.println("[MyDemoScreen] Buscando producto con scroll automático: " + productName);

        String uiAutomatorScroll = "new UiScrollable(new UiSelector().scrollable(true))" +
                ".scrollIntoView(new UiSelector().description(\"" + productName + "\"))";

        try {
            WebElement product = getWait().until(
                    ExpectedConditions.elementToBeClickable(AppiumBy.androidUIAutomator(uiAutomatorScroll))
            );
            product.click();
        } catch (Exception e) {
            String uiAutomatorText = "new UiScrollable(new UiSelector().scrollable(true))" +
                    ".scrollIntoView(new UiSelector().text(\"" + productName + "\"))";
            WebElement product = getWait().until(
                    ExpectedConditions.elementToBeClickable(AppiumBy.androidUIAutomator(uiAutomatorText))
            );
            product.click();
        }
    }

    public void setUnitsAndAddToCart(int units) {
        System.out.println("[MyDemoScreen] Configurando " + units + " unidad(es) y agregando al carrito...");

        WebElement btnAddToCart = getWait().until(
                ExpectedConditions.visibilityOfElementLocated(By.id("com.saucelabs.mydemoapp.android:id/cartBt"))
        );

        for (int i = 1; i < units; i++) {
            WebElement btnPlus = getDriver().findElement(By.id("com.saucelabs.mydemoapp.android:id/plusIV"));
            btnPlus.click();
        }

        btnAddToCart.click();
    }

    public int getCartBadgeCount() {
        System.out.println("[MyDemoScreen] Obteniendo el contador del icono del carrito...");
        WebElement cartBadge = getWait().until(
                ExpectedConditions.visibilityOfElementLocated(By.id("com.saucelabs.mydemoapp.android:id/cartTV"))
        );
        return Integer.parseInt(cartBadge.getText());
    }
}