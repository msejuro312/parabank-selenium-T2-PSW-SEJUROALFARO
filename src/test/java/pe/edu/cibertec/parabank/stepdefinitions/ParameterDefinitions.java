package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.DataTableType;
import io.cucumber.java.ParameterType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.models.Cliente;

import java.util.Map;

public class ParameterDefinitions {

    @ParameterType(".*")
    public Actor actor(String nombre) {
        return OnStage.theActorCalled(nombre);
    }



    @DataTableType
    public Cliente cliente(Map<String, String> fila) {
        return new Cliente(
                fila.get("nombre"),
                fila.get("apellido"),
                fila.get("direccion"),
                fila.get("ciudad"),
                fila.get("estado"),
                fila.get("codigoPostal"),
                fila.get("telefono"),
                fila.get("ssn"),
                fila.get("usuario"),
                fila.get("clave"),
                fila.get("confirmacion")
        );
    }

    @DataTableType
    public Beneficiario beneficiario(Map<String, String> fila) {
        return new Beneficiario(
                fila.get("nombre"),
                fila.get("direccion"),
                fila.get("ciudad"),
                fila.get("estado"),
                fila.get("codigoPostal"),
                fila.get("telefono"),
                fila.get("cuenta")
        );
    }


}
