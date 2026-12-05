package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.time.Duration;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.*;

public class AbrirCuenta implements Task {

    private final String tipo;

    public AbrirCuenta(String tipo) {
        this.tipo = tipo;
    }

    public static AbrirCuenta deTipo(String tipo) {
        return instrumented(AbrirCuenta.class, tipo);
    }

    @Override
    @Step("{0} abre una nueva cuenta de tipo #tipo")
    public <T extends Actor> void performAs(T actor) {
        String cuentaOrigen = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);

        actor.attemptsTo(
                Open.browserOn().thePageNamed("openaccount.page"),
                WaitUntil.the(TIPO_CUENTA, isVisible())
                        .forNoMoreThan(Duration.ofSeconds(15)),
                SelectFromOptions.byVisibleText(tipo).from(TIPO_CUENTA),
                WaitUntil.the(opcionCuentaApertura(cuentaOrigen), isPresent())
                        .forNoMoreThan(Duration.ofSeconds(15)),
                SelectFromOptions.byValue(cuentaOrigen).from(CUENTA_ORIGEN_APERTURA),
                Click.on(BOTON_ABRIR_CUENTA),
                WaitUntil.the(NUEVA_CUENTA, isVisible())
                        .forNoMoreThan(Duration.ofSeconds(15))
        );

        String nuevaCuenta = NUEVA_CUENTA.resolveFor(actor)
                .getText()
                .trim();

        actor.remember(ClavesMemoria.NUEVA_CUENTA, nuevaCuenta);
    }
}