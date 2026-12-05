package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.time.Duration;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.interactions.EscribirSiHayValor.en;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.*;

public class Registrarse implements Task {

    private final Cliente cliente;
    private final boolean esperarExito;

    public Registrarse(Cliente cliente, boolean esperarExito) {
        this.cliente = cliente;
        this.esperarExito = esperarExito;
    }

    public static Registrarse conLosDatos(Cliente cliente) {
        return instrumented(Registrarse.class, cliente, true);
    }

    public static Registrarse paraValidar(Cliente cliente) {
        return instrumented(Registrarse.class, cliente, false);
    }

    @Override
    @Step("{0} completa el formulario de registro")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(NOMBRE, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                en(NOMBRE, cliente.nombre()),
                en(APELLIDO, cliente.apellido()),
                en(DIRECCION, cliente.direccion()),
                en(CIUDAD, cliente.ciudad()),
                en(ESTADO, cliente.estado()),
                en(CODIGO_POSTAL, cliente.codigoPostal()),
                en(TELEFONO, cliente.telefono()),
                en(SSN, cliente.ssn()),
                en(USUARIO, cliente.usuario()),
                en(CLAVE, cliente.clave()),
                en(CONFIRMACION, cliente.confirmacion()),
                Click.on(BOTON_REGISTRAR)
        );

        if (esperarExito) {
            actor.attemptsTo(
                    WaitUntil.the(MENSAJE_EXITO, isVisible())
                            .forNoMoreThan(Duration.ofSeconds(15))
            );
        } else {
            actor.attemptsTo(
                    WaitUntil.the(MENSAJES_ERROR, isVisible())
                            .forNoMoreThan(Duration.ofSeconds(15))
            );
        }

        actor.remember(ClavesMemoria.USUARIO, cliente.usuario());
    }
}
