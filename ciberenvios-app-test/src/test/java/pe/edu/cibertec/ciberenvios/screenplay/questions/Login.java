package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

public class Login {

    public static Question<String> titulo() {
        return Text.of(LoginPage.TITULO).describedAs("el título del login");
    }

    public static Question<String> mensajeDeError() {
        return Text.of(LoginPage.MENSAJE_ERROR).describedAs("el mensaje de error");
    }

    public static Question<Boolean> sigueEnElLogin() {
        return Question.about("si la app sigue en el login")
                .answeredBy(actor -> LoginPage.TITULO.resolveFor(actor).isCurrentlyVisible());
    }
}