package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Envio;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.actions.Click.on;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AnularEnvioRegistrado implements Task {

    public static AnularEnvioRegistrado aceptandoLaConfirmacion() {
        return instrumented(AnularEnvioRegistrado.class);
    }

    @Override
    @Step("{0} anula el envío y acepta la confirmación")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Ensure.that(Envio.estado()).isEqualTo("Registrado"),
                on(DetallePage.ANULAR),
                WaitUntil.the(DetallePage.ACEPTAR_CONFIRMACION, isVisible()).forNoMoreThan(10).seconds(),
                on(DetallePage.ACEPTAR_CONFIRMACION),
                WaitUntil.the(DetallePage.ESTADO, isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(Envio.estado()).isEqualTo("Anulado")
        );
    }
}
