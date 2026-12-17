package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class InicioPage {

    public static final Target BIENVENIDA = Target.the("saludo de bienvenida")
            .located(AppiumBy.id("lbl_bienvenida"));

    public static final Target ENVIAR_PAQUETE = Target.the("botón para enviar un paquete")
            .located(AppiumBy.id("btn_enviar"));

    public static final Target CODIGO_RASTREO = Target.the("campo de código de rastreo")
            .located(AppiumBy.id("inp_codigo"));

    public static final Target RASTREAR = Target.the("botón para rastrear un envío")
            .located(AppiumBy.id("btn_rastrear"));
}
