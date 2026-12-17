package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.actions.Click.on;
import static net.serenitybdd.screenplay.actions.Enter.theValue;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RastrearEnvioPorCodigo implements Task {

    private final String codigo;

    public RastrearEnvioPorCodigo(String codigo) {
        this.codigo = codigo;
    }

    public static RastrearEnvioPorCodigo con(String codigo) {
        return instrumented(RastrearEnvioPorCodigo.class, codigo);
    }

    @Override
    @Step("{0} rastrea el envío '#codigo'")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(InicioPage.CODIGO_RASTREO, isVisible()).forNoMoreThan(10).seconds(),
                theValue(codigo).into(InicioPage.CODIGO_RASTREO),
                OcultarTeclado.siEstaVisible(),
                on(InicioPage.RASTREAR),
                WaitUntil.the(DetallePage.ESTADO, isVisible()).forNoMoreThan(10).seconds()
        );
    }
}
