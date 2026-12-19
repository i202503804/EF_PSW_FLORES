package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class IntentarAnularEnvio implements Task {

    public static IntentarAnularEnvio enElDetalle() {
        return instrumented(IntentarAnularEnvio.class);
    }

    @Override
    @Step("{0} intenta anular el envío")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(DetallePage.ANULAR),
                WaitUntil.the(DetallePage.ERROR_ANULAR, isVisible()).forNoMoreThan(10).seconds()
        );
    }
}