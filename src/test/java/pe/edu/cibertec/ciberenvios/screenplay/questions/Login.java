package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

public class Login {

    public static Question<String> titulo() {
        return Text.of(LoginPage.TITULO).describedAs("el título del login");
    }

    public static Question<String> bienvenida() {
        return Text.of(InicioPage.BIENVENIDA).describedAs("el saludo de bienvenida");
    }

    public static Question<String> mensajeDeError(Target mensaje) {
        return Text.of(mensaje).describedAs("el mensaje de error del login");
    }

    public static Question<Boolean> sigueEnLogin() {
        return actor -> LoginPage.TITULO.resolveFor(actor).isVisible();
    }
}
