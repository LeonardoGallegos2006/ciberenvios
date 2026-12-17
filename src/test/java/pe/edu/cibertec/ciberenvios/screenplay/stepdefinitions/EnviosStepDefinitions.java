package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Envio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvioRegistrado;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RegistrarEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

import java.util.Map;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class EnviosStepDefinitions {

    @When("registra un envío con los siguientes datos")
    public void registraEnvio(DataTable tabla) {
        Map<String, String> datos = tabla.asMap(String.class, String.class);
        theActorInTheSpotlight().attemptsTo(RegistrarEnvio.con(datos));
    }

    @Then("debería recibir una constancia por {string}")
    public void deberiaRecibirConstancia(String montoEsperado) {
        Actor actor = theActorInTheSpotlight();
        actor.attemptsTo(
                WaitUntil.the(ConstanciaPage.CODIGO, isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(Envio.montoConstancia()).isEqualTo(montoEsperado),
                Ensure.that(Envio.codigoConstancia()).isNotEqualTo("")
        );
    }

    @When("rastrea el envío con el código recibido")
    public void rastreaEnvioConCodigoRecibido() {
        theActorInTheSpotlight().attemptsTo(RastrearEnvioRegistrado.conCodigoDeLaConstancia());
    }

    @Then("el envío debería estar {string}")
    public void envioDeberiaEstar(String estadoEsperado) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(DetallePage.ESTADO, isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(Envio.estado()).isEqualTo(estadoEsperado)
        );
    }

    @Then("el detalle debería mostrar el código de la constancia")
    public void detalleDeberiaMostrarCodigoConstancia() {
        Actor actor = theActorInTheSpotlight();
        actor.attemptsTo(
                Ensure.that(Envio.codigoDetalle()).isEqualTo(actor.recall(Envio.CODIGO_MEMORIA))
        );
    }

    @Then("debería ver el mapa de la ruta")
    public void deberiaVerMapaRuta() {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(DetallePage.MAPA, isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(Envio.mapaVisible()).isTrue()
        );
    }
}
