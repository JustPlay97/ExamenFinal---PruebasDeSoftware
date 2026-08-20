package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.TransferenciaScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

public class RealizarTransferencia implements Task {

    private final double monto;
    private final String beneficiario;

    public RealizarTransferencia(double monto, String beneficiario) {
        this.monto = monto;
        this.beneficiario = beneficiario;
    }

    public static RealizarTransferencia de(double monto, String beneficiario) {
        return new RealizarTransferencia(monto, beneficiario);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String montoTexto = String.valueOf((long) monto);

        actor.attemptsTo(
                AbrirTransferencia.desdeElDashboard(),
                SeleccionarBeneficiario.llamado(beneficiario),
                Clear.field(TransferenciaScreen.CAMPO_MONTO),
                Enter.theValue(montoTexto).into(TransferenciaScreen.CAMPO_MONTO),
                OcultarTeclado.siEstaAbierto(),
                Click.on(TransferenciaScreen.BOTON_CONTINUAR)
        );
    }
}