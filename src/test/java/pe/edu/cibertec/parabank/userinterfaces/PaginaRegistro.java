package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaRegistro {

    public static final Target NOMBRE = Target.the("campo First Name")
            .locatedBy("//input[@name='customer.firstName']");

    public static final Target APELLIDO = Target.the("campo Last Name")
            .locatedBy("//input[@name='customer.lastName']");

    public static final Target DIRECCION = Target.the("campo Address")
            .locatedBy("//input[@name='customer.address.street']");

    public static final Target CIUDAD = Target.the("campo City")
            .locatedBy("//input[@name='customer.address.city']");

    public static final Target ESTADO = Target.the("campo State")
            .locatedBy("//input[@name='customer.address.state']");

    public static final Target CODIGO_POSTAL = Target.the("campo Zip Code")
            .locatedBy("//input[@name='customer.address.zipCode']");

    public static final Target TELEFONO = Target.the("campo Phone")
            .locatedBy("//input[@name='customer.phoneNumber']");

    public static final Target SSN = Target.the("campo Social Security Number")
            .locatedBy("//input[@name='customer.ssn']");

    public static final Target USUARIO = Target.the("campo Username")
            .locatedBy("//input[@name='customer.username']");

    public static final Target CLAVE = Target.the("campo Password")
            .locatedBy("//input[@name='customer.password']");

    public static final Target CONFIRMACION = Target.the("campo Confirm Password")
            .locatedBy("//input[@name='repeatedPassword']");

    public static final Target BOTON_REGISTRAR = Target.the("botón Register")
            .locatedBy("//input[@type='submit' and @value='Register']");

    public static final Target MENSAJE_EXITO = Target.the("mensaje de registro exitoso")
            .locatedBy("//div[@id='rightPanel']//p[contains(normalize-space(),'Your account was created successfully')]");

    public static final Target MENSAJES_ERROR = Target.the("mensajes de error del registro")
            .locatedBy("//span[contains(@class,'error')]");

    private PaginaRegistro() {
    }
}
