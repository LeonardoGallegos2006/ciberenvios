package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class RegistroPage {

    public static final Target DESTINO = Target.the("selector de destino")
            .located(AppiumBy.id("spn_destino"));

    public static final Target PESO = Target.the("campo de peso")
            .located(AppiumBy.id("inp_peso"));

    public static final Target SERVICIO_EXPRES = Target.the("opción de servicio exprés")
            .located(AppiumBy.id("opc_expres"));

    public static final Target SERVICIO_ESTANDAR = Target.the("opción de servicio estándar")
            .located(AppiumBy.id("opc_estandar"));

    public static final Target CONTINUAR = Target.the("botón para continuar el registro")
            .located(AppiumBy.id("btn_continuar"));

    public static final Target DESTINATARIO = Target.the("campo de destinatario")
            .located(AppiumBy.id("inp_destinatario"));

    public static final Target DNI = Target.the("campo de DNI")
            .located(AppiumBy.id("inp_dni"));

    public static final Target CELULAR = Target.the("campo de celular")
            .located(AppiumBy.id("inp_celular"));

    public static final Target ENTREGA_DOMICILIO = Target.the("opción de entrega a domicilio")
            .located(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(" +
                            "new UiSelector().resourceId(\"edu.pe.cibertec.ciberenvios:id/opc_domicilio\"))"
            ));

    public static final Target ENTREGA_AGENCIA = Target.the("opción de recojo en agencia")
            .located(AppiumBy.id("opc_agencia"));

    public static final Target DIRECCION = Target.the("campo de dirección")
            .located(AppiumBy.id("inp_direccion"));

    public static final Target CUPON = Target.the("campo de cupón")
            .located(AppiumBy.id("inp_cupon"));

    public static final Target APLICAR_CUPON = Target.the("botón para aplicar el cupón")
            .located(AppiumBy.id("btn_aplicar"));

    public static final Target CUPON_APLICADO = Target.the("confirmación de cupón aplicado")
            .located(AppiumBy.id("lbl_cupon_aplicado"));

    public static final Target PAGO_YAPE = Target.the("opción de pago con Yape")
            .located(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(" +
                            "new UiSelector().resourceId(\"edu.pe.cibertec.ciberenvios:id/opc_yape\"))"
            ));

    public static final Target PAGO_TARJETA = Target.the("opción de pago con tarjeta")
            .located(AppiumBy.id("opc_tarjeta"));

    public static final Target PAGO_EFECTIVO = Target.the("opción de pago en efectivo")
            .located(AppiumBy.id("opc_efectivo"));

    public static final Target ACEPTAR_CONFIRMACION = Target.the("botón para aceptar la confirmación")
            .located(AppiumBy.id("android:id/button1"));

    public static Target opcionDestino(String ciudad) {
        String selector = String.format(
                "new UiSelector().resourceId(\"edu.pe.cibertec.ciberenvios:id/lbl_spinner_opcion\").text(\"%s\")",
                ciudad
        );
        return Target.the("opción de destino " + ciudad).located(AppiumBy.androidUIAutomator(selector));
    }
}
