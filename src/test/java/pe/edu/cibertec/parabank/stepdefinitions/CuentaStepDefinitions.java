package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.questions.ElSaldoDeCuenta;
import pe.edu.cibertec.parabank.questions.ElTextoDeLaPagina;
import pe.edu.cibertec.parabank.tasks.AbrirCuenta;
import pe.edu.cibertec.parabank.tasks.AbrirResumenDeCuentas;
import pe.edu.cibertec.parabank.tasks.Transferir;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import pe.edu.cibertec.parabank.utils.Moneda;

import java.math.BigDecimal;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class CuentaStepDefinitions {

    @When("abre una nueva cuenta de tipo {string}")
    public void abreUnaNuevaCuenta(String tipo) {
        theActorInTheSpotlight().attemptsTo(
                AbrirCuenta.deTipo(tipo)
        );
    }

    @When("transfiere {string} dólares de su cuenta principal a la nueva cuenta")
    public void transfiereDolares(String monto) {
        Actor actor = theActorInTheSpotlight();

        String origen = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);
        String destino = actor.recall(ClavesMemoria.NUEVA_CUENTA);

        actor.attemptsTo(AbrirResumenDeCuentas.actual());

        BigDecimal saldoInicial = actor.asksFor(
                ElSaldoDeCuenta.de(destino)
        );

        actor.remember(ClavesMemoria.SALDO_INICIAL, saldoInicial);

        actor.attemptsTo(
                Transferir.de(origen, destino, monto)
        );
    }

    @Then("debería ver que se transfirieron {string} de su cuenta principal a la nueva cuenta")
    public void deberiaVerLaTransferencia(String monto) {
        Actor actor = theActorInTheSpotlight();

        String origen = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);
        String destino = actor.recall(ClavesMemoria.NUEVA_CUENTA);

        String mensajeEsperado = Moneda.formatear(monto)
                + " has been transferred from account #" + origen
                + " to account #" + destino + ".";

        actor.attemptsTo(
                Ensure.that(ElTextoDeLaPagina.visible())
                        .contains(mensajeEsperado)
        );
    }

    @Then("el saldo de la nueva cuenta en el resumen de cuentas debería aumentar en {string}")
    public void elSaldoDeLaNuevaCuentaAumenta(String monto) {
        Actor actor = theActorInTheSpotlight();

        actor.attemptsTo(AbrirResumenDeCuentas.actual());

        BigDecimal saldoInicial = actor.recall(ClavesMemoria.SALDO_INICIAL);
        BigDecimal saldoActual = actor.asksFor(
                ElSaldoDeCuenta.de(actor.recall(ClavesMemoria.NUEVA_CUENTA))
        );
        BigDecimal incremento = Moneda.parsear(monto);

        actor.attemptsTo(
                Ensure.that(saldoActual.subtract(saldoInicial).compareTo(incremento))
                        .isEqualTo(0)
        );
    }
}