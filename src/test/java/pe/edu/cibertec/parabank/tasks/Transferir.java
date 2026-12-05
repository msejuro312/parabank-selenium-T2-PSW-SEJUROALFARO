package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencia.*;

public class Transferir implements Task {

    private final String origen;
    private final String destino;
    private final String monto;

    public Transferir(String origen, String destino, String monto) {
        this.origen = origen;
        this.destino = destino;
        this.monto = monto;
    }

    public static Transferir de(String origen, String destino, String monto) {
        return instrumented(Transferir.class, origen, destino, monto);
    }

    @Override
    @Step("{0} transfiere #monto de la cuenta #origen a la cuenta #destino")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.browserOn().thePageNamed("transfer.page"),
                WaitUntil.the(opcionCuentaOrigen(origen), isPresent())
                        .forNoMoreThan(Duration.ofSeconds(15)),
                WaitUntil.the(opcionCuentaDestino(destino), isPresent())
                        .forNoMoreThan(Duration.ofSeconds(15)),
                SelectFromOptions.byValue(origen).from(CUENTA_ORIGEN),
                SelectFromOptions.byValue(destino).from(CUENTA_DESTINO),
                Enter.theValue(monto).into(MONTO),
                Click.on(BOTON_TRANSFERIR),
                WaitUntil.the(RESULTADO_TRANSFERENCIA, isVisible())
                        .forNoMoreThan(Duration.ofSeconds(15))
        );
    }
}