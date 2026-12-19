package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.DesplazarHasta;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.RegistrarPage;

import java.util.Map;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegistrarEnvio implements Task {

    public static final String CODIGO_ENVIO = "codigoEnvio";

    private final Map<String, String> datos;

    public RegistrarEnvio(Map<String, String> datos) {
        this.datos = datos;
    }

    public static RegistrarEnvio con(Map<String, String> datos) {
        return instrumented(RegistrarEnvio.class, datos);
    }

    @Override
    @Step("{0} registra un envío")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(InicioPage.ENVIAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(InicioPage.ENVIAR)
        );
        paquete(actor);
        destinatario(actor);
        pago(actor);
    }

    private void paquete(Actor actor) {
        actor.attemptsTo(
                WaitUntil.the(RegistrarPage.DESTINO, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(RegistrarPage.DESTINO),
                WaitUntil.the(RegistrarPage.CIUDAD.of(datos.get("destino")), isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(RegistrarPage.CIUDAD.of(datos.get("destino"))),
                Enter.theValue(datos.get("peso")).into(RegistrarPage.PESO),
                OcultarTeclado.siEstaVisible()
        );
        elegir(actor, datos.get("servicio"));
        actor.attemptsTo(Click.on(RegistrarPage.CONTINUAR));
    }

    private void destinatario(Actor actor) {
        actor.attemptsTo(
                WaitUntil.the(RegistrarPage.DESTINATARIO, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(datos.get("destinatario")).into(RegistrarPage.DESTINATARIO),
                Enter.theValue(datos.get("dni")).into(RegistrarPage.DNI),
                Enter.theValue(datos.get("celular")).into(RegistrarPage.CELULAR),
                OcultarTeclado.siEstaVisible()
        );
        elegir(actor, datos.get("entrega"));
        String direccion = datos.get("direccion");
        if (direccion != null && !direccion.isBlank()) {
            actor.attemptsTo(
                    WaitUntil.the(RegistrarPage.DIRECCION, isVisible()).forNoMoreThan(10).seconds(),
                    Enter.theValue(direccion).into(RegistrarPage.DIRECCION),
                    OcultarTeclado.siEstaVisible()
            );
        }
        actor.attemptsTo(Click.on(RegistrarPage.CONTINUAR));
    }

    private void pago(Actor actor) {
        String cupon = datos.get("cupon");
        if (cupon != null && !cupon.isBlank()) {
            actor.attemptsTo(
                    DesplazarHasta.elId("inp_cupon"),
                    Enter.theValue(cupon).into(RegistrarPage.CUPON),
                    OcultarTeclado.siEstaVisible(),
                    Click.on(RegistrarPage.APLICAR),
                    WaitUntil.the(RegistrarPage.CUPON_APLICADO, isVisible()).forNoMoreThan(10).seconds()
            );
        }
        elegir(actor, datos.get("pago"));
        actor.attemptsTo(
                Click.on(RegistrarPage.CONTINUAR),
                WaitUntil.the(RegistrarPage.ACEPTAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(RegistrarPage.ACEPTAR),
                WaitUntil.the(ConstanciaPage.CODIGO, isVisible()).forNoMoreThan(10).seconds()
        );
        actor.remember(CODIGO_ENVIO, Text.of(ConstanciaPage.CODIGO).answeredBy(actor));
    }

    private void elegir(Actor actor, String opcion) {
        actor.attemptsTo(
                DesplazarHasta.elTexto(opcion),
                Click.on(RegistrarPage.OPCION.of(opcion))
        );
    }
}