package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.questions.TextoDe;
import edu.pe.cibertec.ciberbank.tasks.AceptarConfirmacion;
import edu.pe.cibertec.ciberbank.tasks.EsperarLaPantallaDeLogin;
import edu.pe.cibertec.ciberbank.tasks.IniciarSesion;
import edu.pe.cibertec.ciberbank.tasks.RealizarTransferencia;
import edu.pe.cibertec.ciberbank.tasks.ReiniciarSesionComo;
import edu.pe.cibertec.ciberbank.userinterface.ConfirmacionScreen;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.startsWith;

/**
 * Los hooks @Before/@After ya estan registrados globalmente en
 * LoginStepDefinitions (OnStage.setTheStage / drawTheCurtain). Cucumber
 * los ejecuta para TODOS los escenarios de TODAS las features sin
 * importar en que clase esten declarados, asi que no se duplican aqui.
 */
public class TransferenciaStepDefinitions {

    private static final String CLAVE = "Cibertec123";

    @Dado("que {word} inició sesión con el usuario {string}")
    public void que_inicio_sesion_con_el_usuario(String actor, String usuario) {
        theActorCalled(actor).attemptsTo(
                EsperarLaPantallaDeLogin.queSeMuestre(),
                IniciarSesion.con(usuario, CLAVE)
        );
    }

    @Dado("que {word} cierra sesión y vuelve a ingresar como {string}")
    public void que_cierra_sesion_y_vuelve_a_ingresar_como(String actor, String usuario) {
        theActorCalled(actor).attemptsTo(
                ReiniciarSesionComo.elUsuario(usuario, CLAVE)
        );
    }

    @Cuando("transfiere {double} al beneficiario {string}")
    public void transfiere_al_beneficiario(double monto, String beneficiario) {
        theActorInTheSpotlight().attemptsTo(
                RealizarTransferencia.de(monto, beneficiario)
        );
    }

    @Cuando("intenta transferir {double} al beneficiario {string}")
    public void intenta_transferir_al_beneficiario(double monto, String beneficiario) {
        theActorInTheSpotlight().attemptsTo(
                RealizarTransferencia.de(monto, beneficiario)
        );
    }

    @Y("acepta el diálogo de confirmación")
    public void acepta_el_dialogo_de_confirmacion() {
        theActorInTheSpotlight().attemptsTo(
                AceptarConfirmacion.delaTransferencia()
        );
    }

    @Entonces("debería ver un número de operación generado")
    public void deberia_ver_un_numero_de_operacion_generado() {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(ConfirmacionScreen.NUMERO_OPERACION, isVisible())
                        .forNoMoreThan(15).seconds()
        );
        theActorInTheSpotlight().should(
                seeThat("el número de operación", TextoDe.el(ConfirmacionScreen.NUMERO_OPERACION), startsWith("OP-"))
        );
    }

    @Y("el saldo debería quedar en {string}")
    public void el_saldo_deberia_quedar_en(String saldo) {
        theActorInTheSpotlight().should(
                seeThat("el saldo actualizado", TextoDe.el(ConfirmacionScreen.SALDO_ACTUALIZADO), is(saldo))
        );
    }
}