package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.time.Duration;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.*;

public class PagarServicio implements Task {

    private final Beneficiario beneficiario;
    private final String monto;
    private final String cuentaVerificacion;
    private final boolean esperarExito;

    public PagarServicio(Beneficiario beneficiario,
                         String monto,
                         String cuentaVerificacion,
                         boolean esperarExito) {
        this.beneficiario = beneficiario;
        this.monto = monto;
        this.cuentaVerificacion = cuentaVerificacion;
        this.esperarExito = esperarExito;
    }

    public static PagarServicio con(Beneficiario beneficiario, String monto) {
        return instrumented(PagarServicio.class,
                beneficiario, monto, beneficiario.cuenta(), true);
    }

    public static PagarServicio conVerificacionIncorrecta(
            Beneficiario beneficiario, String monto) {
        return instrumented(PagarServicio.class,
                beneficiario, monto, "999999999", false);
    }

    @Override
    @Step("{0} paga #monto al beneficiario #beneficiario.nombre")
    public <T extends Actor> void performAs(T actor) {
        String cuentaPrincipal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);

        actor.attemptsTo(
                Open.browserOn().thePageNamed("billpay.page"),
                WaitUntil.the(NOMBRE_BENEFICIARIO, isVisible())
                        .forNoMoreThan(Duration.ofSeconds(15)),
                Enter.theValue(beneficiario.nombre()).into(NOMBRE_BENEFICIARIO),
                Enter.theValue(beneficiario.direccion()).into(DIRECCION),
                Enter.theValue(beneficiario.ciudad()).into(CIUDAD),
                Enter.theValue(beneficiario.estado()).into(ESTADO),
                Enter.theValue(beneficiario.codigoPostal()).into(CODIGO_POSTAL),
                Enter.theValue(beneficiario.telefono()).into(TELEFONO),
                Enter.theValue(beneficiario.cuenta()).into(CUENTA_BENEFICIARIO),
                Enter.theValue(cuentaVerificacion).into(VERIFICAR_CUENTA),
                Enter.theValue(monto).into(MONTO),
                SelectFromOptions.byValue(cuentaPrincipal).from(CUENTA_ORIGEN),
                Click.on(BOTON_PAGAR)
        );

        if (esperarExito) {
            actor.attemptsTo(
                    WaitUntil.the(RESULTADO_PAGO, isVisible())
                            .forNoMoreThan(Duration.ofSeconds(15))
            );
        } else {
            actor.attemptsTo(
                    WaitUntil.the(ERROR_CUENTAS, isVisible())
                            .forNoMoreThan(Duration.ofSeconds(15))
            );
        }
    }
}