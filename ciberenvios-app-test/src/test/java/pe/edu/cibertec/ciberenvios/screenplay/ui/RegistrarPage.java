package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class RegistrarPage {

    private static final String APP = "edu.pe.cibertec.ciberenvios:id/";

    public static final Target DESTINO = Target.the("lista de destinos")
            .located(AppiumBy.id("spn_destino"));

    public static final Target CIUDAD = Target.the("ciudad {0}")
            .locatedBy("//*[@resource-id='" + APP + "lbl_spinner_opcion' and @text='{0}']");

    public static final Target PESO = Target.the("campo peso")
            .located(AppiumBy.id("inp_peso"));

    public static final Target OPCION = Target.the("opción {0}")
            .locatedBy("//*[@resource-id='" + APP + "lbl_opcion_titulo' and @text='{0}']");

    public static final Target DESTINATARIO = Target.the("campo destinatario")
            .located(AppiumBy.id("inp_destinatario"));

    public static final Target DNI = Target.the("campo DNI")
            .located(AppiumBy.id("inp_dni"));

    public static final Target CELULAR = Target.the("campo celular")
            .located(AppiumBy.id("inp_celular"));

    public static final Target DIRECCION = Target.the("campo dirección")
            .located(AppiumBy.id("inp_direccion"));

    public static final Target CUPON = Target.the("campo cupón")
            .located(AppiumBy.id("inp_cupon"));

    public static final Target APLICAR = Target.the("botón aplicar cupón")
            .located(AppiumBy.id("btn_aplicar"));

    public static final Target CUPON_APLICADO = Target.the("mensaje de cupón aplicado")
            .located(AppiumBy.id("lbl_cupon_aplicado"));

    public static final Target CONTINUAR = Target.the("botón continuar o pagar")
            .located(AppiumBy.id("btn_continuar"));

    public static final Target ACEPTAR = Target.the("botón aceptar del diálogo")
            .located(AppiumBy.id("android:id/button1"));
}