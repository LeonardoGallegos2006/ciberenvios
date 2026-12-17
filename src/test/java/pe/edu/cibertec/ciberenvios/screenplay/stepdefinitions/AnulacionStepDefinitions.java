package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Envio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AnularEnvioRegistrado;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IntentarAnularEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvioPorCodigo;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class AnulacionStepDefinitions {

    @When("rastrea el envío {string}")
    public void rastreaEnvio(String codigo) {
        theActorInTheSpotlight().attemptsTo(RastrearEnvioPorCodigo.con(codigo));
    }

    @When("anula el envío aceptando el diálogo")
    public void anulaEnvioAceptandoDialogo() {
        theActorInTheSpotlight().attemptsTo(AnularEnvioRegistrado.aceptandoLaConfirmacion());
    }

    @When("intenta anularlo")
    public void intentaAnularlo() {
        theActorInTheSpotlight().attemptsTo(IntentarAnularEnvio.ahora());
    }

    @Then("debería ver el mensaje de anulación {string}")
    public void deberiaVerMensajeDeAnulacion(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Envio.mensajeDeAnulacion()).isEqualTo(mensaje)
        );
    }

    @And("el estado debería seguir siendo {string}")
    public void estadoDeberiaSeguirSiendo(String estadoEsperado) {
        Actor actor = theActorInTheSpotlight();
        actor.attemptsTo(Ensure.that(Envio.estado()).isEqualTo(estadoEsperado));
    }
}
