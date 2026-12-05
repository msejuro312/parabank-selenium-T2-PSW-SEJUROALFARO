package pe.edu.cibertec.parabank.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class Moneda {

    public static String formatear(String monto) {
        String limpio = monto
                .replace("$", "")
                .replace(",", "")
                .trim();

        BigDecimal valor = new BigDecimal(limpio);
        return "$" + valor.setScale(2, RoundingMode.HALF_UP).toPlainString();
    }

    public static BigDecimal parsear(String texto) {
        String limpio = texto
                .replace("$", "")
                .replace(",", "")
                .trim();

        return new BigDecimal(limpio);
    }

    private Moneda() {
    }
}