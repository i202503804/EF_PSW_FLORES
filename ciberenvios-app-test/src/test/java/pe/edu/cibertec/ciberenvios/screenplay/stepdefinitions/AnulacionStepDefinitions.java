package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Detalle;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AnularEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IntentarAnularEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvio;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class AnulacionStepDefinitions {

    @When("anula el envío aceptando el diálogo")
    public void anulaElEnvio() {
        theActorInTheSpotlight().attemptsTo(AnularEnvio.aceptandoElDialogo());
    }

    @When("rastrea el envío {string}")
    public void rastreaElEnvio(String codigo) {
        theActorInTheSpotlight().attemptsTo(RastrearEnvio.conElCodigo(codigo));
    }

    @And("intenta anular el envío")
    public void intentaAnularElEnvio() {
        theActorInTheSpotlight().attemptsTo(IntentarAnularEnvio.enElDetalle());
    }

    @Then("debería ver el mensaje de anulación {string}")
    public void deberiaVerElMensaje(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Detalle.mensajeDeAnulacion()).isEqualTo(mensaje)
        );
    }
}