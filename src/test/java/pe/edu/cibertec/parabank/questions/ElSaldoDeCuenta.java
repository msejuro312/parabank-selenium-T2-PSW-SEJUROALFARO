package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import java.math.BigDecimal;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.saldoDeCuenta;
import static pe.edu.cibertec.parabank.utils.Moneda.parsear;

public class ElSaldoDeCuenta {

    public static Question<BigDecimal> de(String cuenta) {
        return Question.about("el saldo de la cuenta " + cuenta)
                .answeredBy(actor -> parsear(
                        saldoDeCuenta(cuenta)
                                .resolveFor(actor)
                                .waitUntilVisible()
                                .getText()
                ));
    }

    private ElSaldoDeCuenta() {
    }
}