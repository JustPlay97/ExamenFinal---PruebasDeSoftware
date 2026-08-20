package edu.pe.cibertec.ciberbank.tasks;

import io.appium.java_client.android.AndroidDriver;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.thucydides.core.webdriver.WebDriverFacade;
import org.openqa.selenium.WebDriver;

/**
 * La app no tiene boton de "Cerrar sesion": la sesion solo vive en memoria
 * mientras el proceso sigue corriendo. Forzamos un terminate/activate para
 * volver a la pantalla de login, y luego iniciamos sesion con otro usuario.
 */
public class ReiniciarSesionComo implements Task {

    private static final String APP_ID = "edu.pe.cibertec.ciberbank";
    private final String usuario;
    private final String clave;

    public ReiniciarSesionComo(String usuario, String clave) {
        this.usuario = usuario;
        this.clave = clave;
    }

    public static ReiniciarSesionComo elUsuario(String usuario, String clave) {
        return new ReiniciarSesionComo(usuario, clave);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        if (driver instanceof WebDriverFacade) {
            driver = ((WebDriverFacade) driver).getProxiedDriver();
        }
        if (driver instanceof AndroidDriver) {
            AndroidDriver androidDriver = (AndroidDriver) driver;
            androidDriver.terminateApp(APP_ID);
            androidDriver.activateApp(APP_ID);
        }

        actor.attemptsTo(
                EsperarLaPantallaDeLogin.queSeMuestre(),
                IniciarSesion.con(usuario, clave)
        );
    }
}