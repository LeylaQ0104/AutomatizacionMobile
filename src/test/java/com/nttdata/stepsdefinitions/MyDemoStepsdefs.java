package com.nttdata.stepsdefinitions;

import com.nttdata.steps.MyDemoSteps;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

public class MyDemoStepsdefs {

    private MyDemoSteps myDemoSteps = new MyDemoSteps();
    private int cantidadEsperada;

    @Y("valido que carguen correctamente los productos en la galeria")
    public void validoQueCarguenCorrectamenteLosProductosEnLaGaleria() {
        myDemoSteps.validarCargaGaleria();
    }

    @Cuando("agrego {int} del siguiente producto {string}")
    public void agregoUNIDADESDelSiguienteProducto(int unidades, String producto) {
        this.cantidadEsperada = unidades;
        myDemoSteps.agregarProductoYUnidades(producto, unidades);
    }

    @Entonces("valido el carrito de compra actualice correctamente")
    public void validoElCarritoDeCompraActualiceCorrectamente() {
        myDemoSteps.validarActualizacionCarrito(this.cantidadEsperada);
    }
}