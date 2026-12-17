package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class LoginPage {

    public static final Target TITULO = Target.the("título del login")
            .located(AppiumBy.id("lbl_titulo_login"));

    public static final Target USUARIO = Target.the("campo de usuario")
            .located(AppiumBy.id("inp_usuario"));

    public static final Target CLAVE = Target.the("campo de contraseña")
            .located(AppiumBy.id("inp_clave"));

    public static final Target INGRESAR = Target.the("botón para ingresar")
            .located(AppiumBy.id("btn_ingresar"));

    public static final Target ERROR_USUARIO = Target.the("mensaje de usuario obligatorio")
            .located(AppiumBy.id("err_usuario"));

    public static final Target ERROR_CLAVE = Target.the("mensaje de contraseña obligatoria")
            .located(AppiumBy.id("err_clave"));

    public static final Target ERROR_CREDENCIALES = Target.the("mensaje de credenciales inválidas")
            .located(AppiumBy.id("err_login"));
}
