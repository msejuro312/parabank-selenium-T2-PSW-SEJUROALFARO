package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaPagos {

    public static final Target NOMBRE_BENEFICIARIO = Target.the("campo Payee Name")
            .locatedBy("//input[@name='payee.name']");

    public static final Target DIRECCION = Target.the("campo Address")
            .locatedBy("//input[@name='payee.address.street']");

    public static final Target CIUDAD = Target.the("campo City")
            .locatedBy("//input[@name='payee.address.city']");

    public static final Target ESTADO = Target.the("campo State")
            .locatedBy("//input[@name='payee.address.state']");

    public static final Target CODIGO_POSTAL = Target.the("campo Zip Code")
            .locatedBy("//input[@name='payee.address.zipCode']");

    public static final Target TELEFONO = Target.the("campo Phone")
            .locatedBy("//input[@name='payee.phoneNumber']");

    public static final Target CUENTA_BENEFICIARIO = Target.the("campo Account #")
            .locatedBy("//input[@name='payee.accountNumber']");

    public static final Target VERIFICAR_CUENTA = Target.the("campo Verify Account #")
            .locatedBy("//input[@name='verifyAccount']");

    public static final Target MONTO = Target.the("campo Amount")
            .locatedBy("//input[@name='amount']");

    public static final Target CUENTA_ORIGEN = Target.the("cuenta origen del pago")
            .locatedBy("//select[@name='fromAccountId']");

    public static final Target BOTON_PAGAR = Target.the("botón Send Payment")
            .locatedBy("//input[@type='button' and @value='Send Payment']");

    public static final Target RESULTADO_PAGO = Target.the("resultado del pago")
            .locatedBy("//div[@id='billpayResult']");

    public static final Target ERROR_CUENTAS = Target.the("error de cuentas distintas")
            .locatedBy("//span[@id='validationModel-verifyAccount-mismatch']");

    private PaginaPagos() {
    }
}