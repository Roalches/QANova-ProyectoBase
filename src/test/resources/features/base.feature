Feature: Feature Inicial

  Scenario: Levantar url almacenada en config
    Given abro el navegador en la url configurada
    And ingreso texto "Automatizacion" en el campo de busqueda
    Then hago click al boton "Buscar con Google"
