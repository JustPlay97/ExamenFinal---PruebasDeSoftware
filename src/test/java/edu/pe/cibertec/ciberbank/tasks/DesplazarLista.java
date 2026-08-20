package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.MovimientosScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.thucydides.core.webdriver.WebDriverFacade;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.time.Duration;
import java.util.Collections;

public class DesplazarLista implements Task {

    public static DesplazarLista hastaElFinal() {
        return new DesplazarLista();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        WebElement lista = MovimientosScreen.LISTA_MOVIMIENTOS
                .resolveFor(actor);

        int centroX = lista.getRect().getX()
                + lista.getRect().getWidth() / 2;

        int inicioY = lista.getRect().getY()
                + (int) (lista.getRect().getHeight() * 0.85);

        int finalY = lista.getRect().getY()
                + (int) (lista.getRect().getHeight() * 0.15);

        PointerInput dedo = new PointerInput(
                PointerInput.Kind.TOUCH,
                "dedo"
        );

        WebDriver driver = BrowseTheWeb.as(actor).getDriver();

        if (driver instanceof WebDriverFacade) {
            driver = ((WebDriverFacade) driver).getProxiedDriver();
        }

        RemoteWebDriver remoteDriver = (RemoteWebDriver) driver;

        for (int i = 0; i < 2; i++) {

            Sequence swipe = new Sequence(dedo, i);

            swipe.addAction(
                    dedo.createPointerMove(
                            Duration.ZERO,
                            PointerInput.Origin.viewport(),
                            centroX,
                            inicioY
                    )
            );

            swipe.addAction(
                    dedo.createPointerDown(
                            PointerInput.MouseButton.LEFT.asArg()
                    )
            );

            swipe.addAction(
                    dedo.createPointerMove(
                            Duration.ofMillis(1000),
                            PointerInput.Origin.viewport(),
                            centroX,
                            finalY
                    )
            );

            swipe.addAction(
                    dedo.createPointerUp(
                            PointerInput.MouseButton.LEFT.asArg()
                    )
            );

            remoteDriver.perform(
                    Collections.singletonList(swipe)
            );

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}