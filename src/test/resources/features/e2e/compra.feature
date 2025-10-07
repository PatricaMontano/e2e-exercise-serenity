Feature: Flujo de compra en SauceDemo

  Scenario: El usuario completa una compra exitosa
    Given que el usuario abre la página de SauceDemo
    When inicia sesión con credenciales válidas
    And agrega dos productos al carrito
    And realiza el proceso de checkout
    Then debe ver el mensaje "THANK YOU FOR YOUR ORDER"
