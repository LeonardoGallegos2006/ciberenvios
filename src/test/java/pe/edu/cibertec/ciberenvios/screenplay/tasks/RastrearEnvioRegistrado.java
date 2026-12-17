package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Envio;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.actions.Click.on;
import static net.serenitybdd.screenplay.actions.Enter.theValue;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RastrearEnvioRegistrado implements Task {

    public static RastrearEnvioRegistrado conCodigoDeLaConstancia() {
        return instrumented(RastrearEnvioRegistrado.class);
    }

    @Override
    @Step("{0} rastrea el envío usando el código guardado de la constancia")
    public <T extends Actor> void performAs(T actor) {
        String codigo = actor.recall(Envio.CODIGO_MEMORIA);
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalStateException("No hay un código de constancia guardado en la memoria del actor");
        }

        actor.attemptsTo(
                on(ConstanciaPage.IR_A_INICIO),
                WaitUntil.the(InicioPage.CODIGO_RASTREO, isVisible()).forNoMoreThan(10).seconds(),
                theValue(codigo).into(InicioPage.CODIGO_RASTREO),
                OcultarTeclado.siEstaVisible(),
                on(InicioPage.RASTREAR),
                WaitUntil.the(DetallePage.ESTADO, isVisible()).forNoMoreThan(10).seconds()
        );
    }
}
