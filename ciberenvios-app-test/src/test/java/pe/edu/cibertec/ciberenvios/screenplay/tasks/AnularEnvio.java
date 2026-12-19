package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.RegistrarPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.containsText;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AnularEnvio implements Task {

    public static AnularEnvio aceptandoElDialogo() {
        return instrumented(AnularEnvio.class);
    }

    @Override
    @Step("{0} anula el envío y acepta el diálogo")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(DetallePage.ANULAR),
                WaitUntil.the(RegistrarPage.ACEPTAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(RegistrarPage.ACEPTAR),
                WaitUntil.the(DetallePage.ESTADO, containsText("Anulado")).forNoMoreThan(10).seconds()
        );
    }
}