package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.CUENTA_PRINCIPAL;

public class AbrirResumenDeCuentas {

    public static Performable actual() {
        return Task.where("{0} abre el resumen de cuentas",
                Open.browserOn().thePageNamed("overview.page"),
                WaitUntil.the(CUENTA_PRINCIPAL, isVisible())
                        .forNoMoreThan(Duration.ofSeconds(15))
        );
    }

    private AbrirResumenDeCuentas() {
    }
}