package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaCuentas {

    public static final Target CUENTA_PRINCIPAL = Target.the("primera cuenta del resumen")
            .locatedBy("//table[@id='accountTable']//tbody/tr[1]/td[1]/a");

    public static final Target TIPO_CUENTA = Target.the("tipo de cuenta")
            .locatedBy("//select[@id='type']");

    public static final Target CUENTA_ORIGEN_APERTURA = Target.the("cuenta origen de la apertura")
            .locatedBy("//select[@id='fromAccountId']");

    public static final Target BOTON_ABRIR_CUENTA = Target.the("botón Open New Account")
            .locatedBy("//input[@type='button' and @value='Open New Account']");

    public static final Target NUEVA_CUENTA = Target.the("número de la nueva cuenta")
            .locatedBy("//a[@id='newAccountId']");

    public static final Target RESULTADO_APERTURA = Target.the("resultado de apertura")
            .locatedBy("//div[@id='openAccountResult']");

    public static Target opcionCuentaApertura(String cuenta) {
        return Target.the("opción de cuenta " + cuenta)
                .locatedBy("//select[@id='fromAccountId']/option[@value='" + cuenta + "']");
    }

    public static Target saldoDeCuenta(String cuenta) {
        return Target.the("saldo de la cuenta " + cuenta)
                .locatedBy("//table[@id='accountTable']//tr[td[1]/a[normalize-space()='"
                        + cuenta + "']]/td[2]");
    }

    private PaginaCuentas() {
    }
}