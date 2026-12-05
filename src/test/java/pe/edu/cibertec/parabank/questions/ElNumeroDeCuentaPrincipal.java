package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.CUENTA_PRINCIPAL;

public class ElNumeroDeCuentaPrincipal {

    public static Question<String> actual() {
        return Question.about("el número de la cuenta principal")
                .answeredBy(actor -> CUENTA_PRINCIPAL.resolveFor(actor)
                        .waitUntilVisible()
                        .getText()
                        .trim());
    }

    private ElNumeroDeCuentaPrincipal() {
    }
}