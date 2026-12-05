# Pregunta 1: Registro de clientes
#
# Escribe aquí la Feature de registro (etiqueta @registro).

@registro
Feature: Registro de clientes en ParaBank
  Como visitante de ParaBank
  Quiero registrarme como cliente
  Para acceder a los servicios bancarios en linea



# Escenario 1 (@smoke): registro exitoso con un usuario generado dinámicamente.
#   Resultado esperado:
#     título  -> "Welcome <usuario>"
#     mensaje -> "Your account was created successfully. You are now logged in."
#
  @smoke @regresion
  Scenario: Registro exitoso de un cliente
    Given que Ana quiere registrarse en ParaBank con los siguientes datos
      | nombre       | Ana            |
      | apellido     | Sejuro         |
      | direccion    | Av. Prueba 123 |
      | ciudad       | Lima           |
      | estado       | Lima           |
      | codigoPostal | 15001          |
      | telefono     | 987654321      |
      | ssn          | 123456789      |
      | usuario      |                |
      | clave        | Clave123       |
      | confirmacion | Clave123       |
    When completa el formulario de registro
    Then debería ver el título de bienvenida con el usuario generado
    And debería ver el mensaje "Your account was created successfully. You are now logged in."

# Escenario 2 (@validaciones): Scenario Outline con al menos tres ejemplos.
#   nombre vacío                      -> "First name is required."
#   número de seguro social vacío     -> "Social Security Number is required."
#   confirmación de contraseña distinta -> "Passwords did not match."
#
# Usa una tabla de datos vertical para el formulario y conviértela al modelo Cliente.

  @validaciones @regresion
  Scenario Outline: Validaciones del formulario de registro
    Given que Ana quiere registrarse en ParaBank con los siguientes datos
      | nombre       | <nombre>       |
      | apellido     | Sejuro         |
      | direccion    | Av. Prueba 123 |
      | ciudad       | Lima           |
      | estado       | Lima           |
      | codigoPostal | 15001          |
      | telefono     | 987654321      |
      | ssn          | <ssn>          |
      | usuario      |                |
      | clave        | Clave123       |
      | confirmacion | <confirmacion> |
    When intenta completar el formulario de registro
    Then debería ver el error "<error>"

    Examples:
      | caso                  | nombre | ssn       | confirmacion | error                              |
      | nombre vacio          |        | 123456789 | Clave123     | First name is required.            |
      | ssn vacio             | Ana    |           | Clave123     | Social Security Number is required. |
      | confirmacion distinta | Ana    | 123456789 | OtraClave    | Passwords did not match.           |
