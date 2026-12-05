package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.questions.ElTextoDeLaPagina;
import pe.edu.cibertec.parabank.questions.ElTitulo;
import pe.edu.cibertec.parabank.questions.LosErrores;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class ComunesStepDefinitions {

    @Then("debería ver el mensaje {string}")
    public void deberiaVerElMensaje(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElTextoDeLaPagina.visible()).contains(mensaje)
        );
    }

    @Then("debería ver el título {string}")
    public void deberiaVerElTitulo(String titulo) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElTitulo.deLaPagina()).isEqualTo(titulo)
        );
    }

    @Then("debería ver el error {string}")
    public void deberiaVerElError(String error) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(LosErrores.mostrados()).contains(error)
        );
    }

    @Then("debería ver el título de bienvenida con el usuario generado")
    public void deberiaVerElTituloDeBienvenida() {
        String usuario = theActorInTheSpotlight().recall(ClavesMemoria.USUARIO);

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElTitulo.deLaPagina())
                        .isEqualTo("Welcome " + usuario)
        );
    }
}