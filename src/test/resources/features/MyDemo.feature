# language: es
Característica: Validar la funcionalidad del carrito de compras en MyDemoApp

  @MyDemo @Regression
  Esquema del escenario: Validar la actualización correcta del carrito al agregar productos
    Dado estoy en la aplicación "mydemo"
    Y valido que carguen correctamente los productos en la galeria
    Cuando agrego <UNIDADES> del siguiente producto "<PRODUCTO>"
    Entonces valido el carrito de compra actualice correctamente
    Y cierro el aplicativo "com.saucelabs.mydemoapp.android"

    Ejemplos:
      | PRODUCTO                  | UNIDADES |
      | Sauce Labs Backpack       | 1        |
      | Sauce Labs Bolt T-Shirt   | 1        |
      | Sauce Labs Bike Light     | 2        |