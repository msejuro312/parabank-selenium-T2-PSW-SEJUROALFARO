package pe.edu.cibertec.parabank.utils;

import pe.edu.cibertec.parabank.models.Cliente;

import java.util.concurrent.ThreadLocalRandom;

public final class DatosDePrueba {

    public static String usuarioAleatorio() {
        return "alumno" + ThreadLocalRandom.current().nextInt(100_000, 1_000_000);
    }

    public static String ssnAleatorio() {
        return String.valueOf(ThreadLocalRandom.current().nextInt(100_000_000, 1_000_000_000));
    }

    public static Cliente clienteValido() {
        return new Cliente(
                "Ana",
                "Sejuro",
                "Av. Prueba 123",
                "Lima",
                "Lima",
                "15001",
                "987654321",
                ssnAleatorio(),
                usuarioAleatorio(),
                "Clave123",
                "Clave123"
        );
    }

    private DatosDePrueba() {
    }
}