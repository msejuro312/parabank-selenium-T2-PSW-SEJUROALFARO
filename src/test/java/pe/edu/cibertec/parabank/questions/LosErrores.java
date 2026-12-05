package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

import java.util.Collection;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.MENSAJES_ERROR;

public class LosErrores {

    public static Question<Collection<String>> mostrados() {
        return Question.about("los mensajes de error del registro")
                .answeredBy(actor -> {
                    MENSAJES_ERROR.resolveFor(actor).waitUntilVisible();
                    return Text.ofEach(MENSAJES_ERROR).answeredBy(actor);
                });
    }

    private LosErrores() {
    }
}
