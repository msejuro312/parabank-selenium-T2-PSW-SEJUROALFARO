package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaPrincipal.CONTENIDO;

public class ElTextoDeLaPagina {

    public static Question<String> visible() {
        return Question.about("el texto visible de la página")
                .answeredBy(actor -> CONTENIDO.resolveFor(actor)
                        .waitUntilVisible()
                        .getText());
    }

    private ElTextoDeLaPagina() {
    }
}