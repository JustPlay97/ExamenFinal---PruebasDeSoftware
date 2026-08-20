package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class TransferenciaScreen {

    private static final String PAQUETE = "edu.pe.cibertec.ciberbank:id/";

    private TransferenciaScreen() {
    }

    public static final Target SPINNER_BENEFICIARIO =
            Target.the("desplegable de beneficiario").located(By.id(PAQUETE + "spn_beneficiario"));

    public static final Target CAMPO_MONTO =
            Target.the("campo Monto").located(By.id(PAQUETE + "inp_monto"));

    public static final Target BOTON_CONTINUAR =
            Target.the("botón Continuar").located(By.id(PAQUETE + "btn_continuar"));

    public static final Target ERROR_TRANSFERENCIA =
            Target.the("mensaje de error de transferencia").located(By.id(PAQUETE + "err_transferencia"));

    public static Target opcionDelDesplegable(String opcion) {
        return Target.the("opción: " + opcion)
                .located(By.xpath("//android.widget.TextView[@resource-id='" + PAQUETE + "lbl_spinner_opcion' and contains(@text, '" + opcion + "')]"));
    }
}