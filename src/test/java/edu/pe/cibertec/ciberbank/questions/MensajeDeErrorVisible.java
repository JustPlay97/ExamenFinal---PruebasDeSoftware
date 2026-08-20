package edu.pe.cibertec.ciberbank.questions;

import edu.pe.cibertec.ciberbank.userinterface.LoginScreen;
import edu.pe.cibertec.ciberbank.userinterface.TransferenciaScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

import java.util.List;

public class MensajeDeErrorVisible implements Question<String> {

    private static final List<Target> POSIBLES_MENSAJES = List.of(
            LoginScreen.ERROR_USUARIO,
            LoginScreen.ERROR_CLAVE,
            LoginScreen.ERROR_LOGIN,
            TransferenciaScreen.ERROR_TRANSFERENCIA
    );

    public static MensajeDeErrorVisible enPantalla() {
        return new MensajeDeErrorVisible();
    }

    @Override
    public String answeredBy(Actor actor) {
        for (Target posible : POSIBLES_MENSAJES) {
            if (posible.resolveFor(actor).isCurrentlyVisible()) {
                return posible.resolveFor(actor).getText();
            }
        }
        throw new AssertionError("No se encontró ningún mensaje de error visible en pantalla.");
    }
}