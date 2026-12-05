package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.Transpose;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.questions.ElTextoDeLaPagina;
import pe.edu.cibertec.parabank.tasks.PagarServicio;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import pe.edu.cibertec.parabank.utils.Moneda;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class PagoStepDefinitions {

    @When("paga {string} al beneficiario con los siguientes datos:")
    public void pagaAlBeneficiario(String monto,
                                   @Transpose Beneficiario beneficiario) {
        theActorInTheSpotlight().attemptsTo(
                PagarServicio.con(beneficiario, monto)
        );
    }

    @When("intenta pagar {string} al beneficiario con una cuenta de verificación distinta:")
    public void intentaPagarConCuentaDistinta(
            String monto,
            @Transpose Beneficiario beneficiario) {
        theActorInTheSpotlight().attemptsTo(
                PagarServicio.conVerificacionIncorrecta(beneficiario, monto)
        );
    }

    @Then("debería ver el mensaje de pago exitoso al beneficiario {string} por el monto {string}")
    public void deberiaVerElMensajeDePago(String beneficiario, String monto) {
        Actor actor = theActorInTheSpotlight();

        String cuentaPrincipal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);

        String mensajeEsperado = "Bill Payment to " + beneficiario
                + " in the amount of " + Moneda.formatear(monto)
                + " from account " + cuentaPrincipal
                + " was successful.";

        actor.attemptsTo(
                Ensure.that(ElTextoDeLaPagina.visible())
                        .contains(mensajeEsperado)
        );
    }
}