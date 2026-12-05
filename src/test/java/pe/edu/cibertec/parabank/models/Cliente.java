package pe.edu.cibertec.parabank.models;

import static java.util.Objects.requireNonNullElse;

public record Cliente(String nombre, String apellido, String direccion, String ciudad, String estado,
                      String codigoPostal, String telefono, String ssn,
                      String usuario, String clave, String confirmacion) {

    public Cliente {
        nombre = requireNonNullElse(nombre, "");
        apellido = requireNonNullElse(apellido, "");
        direccion = requireNonNullElse(direccion, "");
        ciudad = requireNonNullElse(ciudad, "");
        estado = requireNonNullElse(estado, "");
        codigoPostal = requireNonNullElse(codigoPostal, "");
        telefono = requireNonNullElse(telefono, "");
        ssn = requireNonNullElse(ssn, "");
        usuario = requireNonNullElse(usuario, "");
        clave = requireNonNullElse(clave, "");
        confirmacion = requireNonNullElse(confirmacion, "");
    }

    public Cliente conUsuario(String nuevoUsuario) {
        return new Cliente(nombre, apellido, direccion, ciudad, estado,
                codigoPostal, telefono, ssn, nuevoUsuario, clave, confirmacion);
    }
}