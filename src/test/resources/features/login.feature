@login
Feature: Inicio de sesión

  Scenario: Ingreso exitoso
    Given que Ana abre CiberEnvíos
    When Ana ingresa con usuario "ana" y contraseña "Cibertec123"
    Then debería ver el saludo "Hola, Ana Flores"

  Scenario Outline: Validar credenciales de acceso
    Given que Ana abre CiberEnvíos
    When Ana ingresa con usuario "<usuario>" y contraseña "<clave>"
    Then debería ver el mensaje de error "<mensaje>" y seguir en el login

    Examples:
      | usuario | clave      | mensaje                      |
      |         | Cibertec123 | El usuario es obligatorio    |
      | ana     |             | La contraseña es obligatoria |
      | ana     | incorrecta  | Credenciales inválidas       |
