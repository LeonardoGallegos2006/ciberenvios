package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class DetallePage {

    public static final Target ESTADO = Target.the("estado del envío")
            .located(AppiumBy.id("lbl_estado"));

    public static final Target CODIGO = Target.the("código del envío en el detalle")
            .located(AppiumBy.id("lbl_codigo"));

    public static final Target MAPA = Target.the("mapa de la ruta")
            .located(AppiumBy.id("bloque_mapa"));

    public static final Target ANULAR = Target.the("botón para anular el envío")
            .located(AppiumBy.id("btn_anular"));

    public static final Target ERROR_ANULACION = Target.the("mensaje que impide anular el envío")
            .located(AppiumBy.id("err_anular"));

    public static final Target ACEPTAR_CONFIRMACION = Target.the("botón para aceptar la anulación")
            .located(AppiumBy.id("android:id/button1"));
}
