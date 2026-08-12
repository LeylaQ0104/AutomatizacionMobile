package com.nttdata.steps;

import com.nttdata.screens.AppConfigScreen;
import com.nttdata.screens.MyDemoScreen;
import org.junit.Assert;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class MyDemoSteps {

    private MyDemoScreen myDemoScreen = new MyDemoScreen();

    public void validarCargaGaleria() {
        System.out.println("[MyDemoSteps] Ejecutando validación de la galería");
        boolean estaCargado = myDemoScreen.isGalleryLoaded();
        Assert.assertTrue("Error: La galería de productos no cargó correctamente.", estaCargado);
    }

    public void agregarProductoYUnidades(String producto, int unidades) {
        System.out.println("[MyDemoSteps] Agregando " + unidades + " unidad(es) de: " + producto);
        myDemoScreen.selectProduct(producto);
        myDemoScreen.setUnitsAndAddToCart(unidades);
    }

    public void validarActualizacionCarrito(int unidadesEsperadas) {
        System.out.println("[MyDemoSteps] Validando unidades esperadas: " + unidadesEsperadas);
        int unidadesActuales = myDemoScreen.getCartBadgeCount();
        System.out.println("[MyDemoSteps] Unidades encontradas en el carrito: " + unidadesActuales);
        Assert.assertEquals(
                "BUG DETECTADO EN APK: Se solicitaron " + unidadesEsperadas + " unidad(es), pero el carrito mostró " + unidadesActuales,
                unidadesEsperadas,
                unidadesActuales
        );
    }
}