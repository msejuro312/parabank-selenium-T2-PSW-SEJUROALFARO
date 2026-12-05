package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.Transpose;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.tasks.AbrirParaBank;
import pe.edu.cibertec.parabank.tasks.IrAlRegistro;
import pe.edu.cibertec.parabank.tasks.Registrarse;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;
import pe.edu.cibertec.parabank.questions.ElNumeroDeCuentaPrincipal;
import pe.edu.cibertec.parabank.tasks.AbrirResumenDeCuentas;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class RegistroStepDefinitions {

    @Given("que {actor} quiere registrarse en ParaBank con los siguientes datos")
    public void quiereRegistrarse(Actor actor, @Transpose Cliente cliente) {
        String usuario = cliente.usuario().isBlank()
                ? DatosDePrueba.usuarioAleatorio()
                : cliente.usuario();

        Cliente clienteConUsuario = cliente.conUsuario(usuario);

        System.out.println("Usuario generado para el registro: " + usuario);

        actor.remember(ClavesMemoria.USUARIO, usuario);
        actor.remember(ClavesMemoria.CLIENTE, clienteConUsuario);

        actor.wasAbleTo(
                AbrirParaBank.enLaPaginaPrincipal(),
                IrAlRegistro.desdeLaPaginaPrincipal()
        );
    }

    @Given("que {actor} es un cliente registrado en ParaBank")
    public void esClienteRegistrado(Actor actor) {
        Cliente cliente = DatosDePrueba.clienteValido();

        System.out.println("Cliente registrado para el escenario: " + cliente.usuario());

        actor.wasAbleTo(
                AbrirParaBank.enLaPaginaPrincipal(),
                IrAlRegistro.desdeLaPaginaPrincipal(),
                Registrarse.conLosDatos(cliente),
                AbrirResumenDeCuentas.actual()
        );

        actor.remember(ClavesMemoria.USUARIO, cliente.usuario());
        actor.remember(ClavesMemoria.CLIENTE, cliente);

        String cuentaPrincipal = actor.asksFor(
                ElNumeroDeCuentaPrincipal.actual()
        );

        actor.remember(ClavesMemoria.CUENTA_PRINCIPAL, cuentaPrincipal);
    }

    @When("completa el formulario de registro")
    public void completaElFormularioDeRegistro() {
        Cliente cliente = theActorInTheSpotlight().recall(ClavesMemoria.CLIENTE);

        theActorInTheSpotlight().attemptsTo(
                Registrarse.conLosDatos(cliente)
        );
    }

    @When("intenta completar el formulario de registro")
    public void intentaCompletarElFormularioDeRegistro() {
        Cliente cliente = theActorInTheSpotlight().recall(ClavesMemoria.CLIENTE);

        theActorInTheSpotlight().attemptsTo(
                Registrarse.paraValidar(cliente)
        );
    }
}
