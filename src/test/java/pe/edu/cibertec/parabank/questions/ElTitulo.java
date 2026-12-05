package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaPrincipal.TITULO;

public class ElTitulo {

    public static Question<String> deLaPagina() {
        return Question.about("el título de la página")
                .answeredBy(actor -> TITULO.resolveAllFor(actor)
                        .stream()
                        .filter(WebElementFacade::isDisplayed)
                        .map(WebElementFacade::getText)
                        .findFirst()
                        .orElse(""));
    }

    private ElTitulo() {
    }
}