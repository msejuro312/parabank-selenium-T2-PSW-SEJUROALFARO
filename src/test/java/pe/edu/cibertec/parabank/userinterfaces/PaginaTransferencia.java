package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaTransferencia {

    public static final Target MONTO = Target.the("campo Amount")
            .locatedBy("//input[@id='amount']");

    public static final Target CUENTA_ORIGEN = Target.the("cuenta origen")
            .locatedBy("//select[@id='fromAccountId']");

    public static final Target CUENTA_DESTINO = Target.the("cuenta destino")
            .locatedBy("//select[@id='toAccountId']");

    public static final Target BOTON_TRANSFERIR = Target.the("botón Transfer")
            .locatedBy("//input[@type='submit' and @value='Transfer']");

    public static final Target RESULTADO_TRANSFERENCIA = Target.the("resultado de la transferencia")
            .locatedBy("//div[@id='showResult']");

    public static Target opcionCuentaOrigen(String cuenta) {
        return Target.the("opción de cuenta origen " + cuenta)
                .locatedBy("//select[@id='fromAccountId']/option[@value='" + cuenta + "']");
    }

    public static Target opcionCuentaDestino(String cuenta) {
        return Target.the("opción de cuenta destino " + cuenta)
                .locatedBy("//select[@id='toAccountId']/option[@value='" + cuenta + "']");
    }

    private PaginaTransferencia() {
    }
}