package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.actions.Click.on;
import static net.serenitybdd.screenplay.actions.Enter.theValue;

public class IngresarCredenciales implements Task {

    private final String usuario;
    private final String clave;

    public IngresarCredenciales(String usuario, String clave) {
        this.usuario = usuario;
        this.clave = clave;
    }

    public static IngresarCredenciales con(String usuario, String clave) {
        return instrumented(IngresarCredenciales.class, usuario, clave);
    }

    @Override
    @Step("{0} intenta ingresar a CiberEnvíos con el usuario '#usuario'")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                theValue(usuario).into(LoginPage.USUARIO),
                theValue(clave).into(LoginPage.CLAVE),
                OcultarTeclado.siEstaVisible(),
                on(LoginPage.INGRESAR)
        );
    }
}
