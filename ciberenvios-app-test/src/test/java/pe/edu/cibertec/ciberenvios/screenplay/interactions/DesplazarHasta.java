package pe.edu.cibertec.ciberenvios.screenplay.interactions;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.thucydides.core.webdriver.WebDriverFacade;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class DesplazarHasta implements Interaction {

    private final String selector;

    public DesplazarHasta(String selector) {
        this.selector = selector;
    }

    public static DesplazarHasta elId(String id) {
        return instrumented(DesplazarHasta.class, "resourceIdMatches(\".*:id/" + id + "\")");
    }

    public static DesplazarHasta elTexto(String texto) {
        return instrumented(DesplazarHasta.class, "text(\"" + texto + "\")");
    }

    @Override
    @Step("{0} se desplaza hasta #selector")
    public <T extends Actor> void performAs(T actor) {
        WebDriverFacade facade = (WebDriverFacade) BrowseTheWeb.as(actor).getDriver();
        AndroidDriver driver = (AndroidDriver) facade.getProxiedDriver();
        try {
            driver.findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true))"
                            + ".scrollIntoView(new UiSelector()." + selector + ")"));
        } catch (Exception yaVisibleOSinScroll) {
            // Si ya está en pantalla o no hay scroll, se continúa con la acción siguiente.
        }
    }
}