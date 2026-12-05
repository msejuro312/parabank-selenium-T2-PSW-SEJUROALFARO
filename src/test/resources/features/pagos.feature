# Pregunta 3: Pago de servicios (Bill Pay)
#
# Escribe aquí la Feature de pagos (etiqueta @pagos).
# Reutiliza el paso "Given que Ana es un cliente registrado en ParaBank".

@pagos
Feature: Pago de servicios
  Como cliente de ParaBank
  Quiero pagar servicios
  Para mantener mis cuentas al dia

  Background:
    Given que Ana es un cliente registrado en ParaBank


# Escenario 1 (@regresion): Scenario Outline con dos pagos desde la cuenta principal.
#   beneficiario "Luz del Sur", monto 120.50
#   beneficiario "Sedapal",     monto 45
#   Resultado esperado:
#     título  -> "Bill Payment Complete"
#     mensaje -> "Bill Payment to <beneficiario> in the amount of $<monto> from account <cuenta principal> was successful."
#     (el monto se muestra con dos decimales, por ejemplo $45.00)


  @smoke @regresion
  Scenario Outline: Pago exitoso de servicios
    When paga "<monto>" al beneficiario con los siguientes datos:
      | nombre       | <beneficiario>    |
      | direccion    | Av. Servicios 123 |
      | ciudad       | Lima              |
      | estado       | Lima              |
      | codigoPostal | 15001             |
      | telefono     | 987654321         |
      | cuenta       | 123456789         |
    Then debería ver el título "Bill Payment Complete"
    And debería ver el mensaje de pago exitoso al beneficiario "<beneficiario>" por el monto "<monto>"

    Examples:
      | beneficiario | monto  |
      | Luz del Sur  | 120.50 |
      | Sedapal      | 45     |


# Escenario 2 (@validaciones): la cuenta de verificación no coincide con el número de cuenta.
#   mensaje -> "The account numbers do not match."


  @validaciones @regresion
  Scenario: Cuenta de verificacion distinta
    When intenta pagar "45" al beneficiario con una cuenta de verificación distinta:
      | nombre       | Luz del Sur       |
      | direccion    | Av. Servicios 123 |
      | ciudad       | Lima              |
      | estado       | Lima              |
      | codigoPostal | 15001             |
      | telefono     | 987654321         |
      | cuenta       | 123456789         |
    Then debería ver el mensaje "The account numbers do not match."