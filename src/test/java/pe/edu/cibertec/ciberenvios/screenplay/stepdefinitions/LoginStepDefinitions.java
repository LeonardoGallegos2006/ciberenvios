package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Login;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AbrirCiberEnvios;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IngresarCredenciales;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class LoginStepDefinitions {

    @Given("que {actor} ingresó a CiberEnvíos")
    public void ingresoACiberEnvios(Actor actor) {
        actor.attemptsTo(
                AbrirCiberEnvios.enElLogin(),
                IngresarCredenciales.con("ana", "Cibertec123"),
                WaitUntil.the(InicioPage.BIENVENIDA, isVisible()).forNoMoreThan(10).seconds()
        );
    }

    @When("{actor} ingresa con usuario {string} y contraseña {string}")
    public void ingresaConUsuarioYContrasena(Actor actor, String usuario, String clave) {
        actor.attemptsTo(IngresarCredenciales.con(usuario, clave));
    }

    @Then("debería ver el saludo {string}")
    public void deberiaVerElSaludo(String saludo) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(InicioPage.BIENVENIDA, isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(Login.bienvenida()).isEqualTo(saludo)
        );
    }

    @Then("debería ver el mensaje de error {string} y seguir en el login")
    public void deberiaVerElErrorYSeguirEnLogin(String mensajeEsperado) {
        Actor actor = theActorInTheSpotlight();
        actor.attemptsTo(
                WaitUntil.the(errorEsperado(mensajeEsperado), isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(Login.mensajeDeError(errorEsperado(mensajeEsperado))).isEqualTo(mensajeEsperado),
                Ensure.that(Login.sigueEnLogin()).isTrue()
        );
    }

    private static net.serenitybdd.screenplay.targets.Target errorEsperado(String mensaje) {
        return switch (mensaje) {
            case "El usuario es obligatorio" -> LoginPage.ERROR_USUARIO;
            case "La contraseña es obligatoria" -> LoginPage.ERROR_CLAVE;
            case "Credenciales inválidas" -> LoginPage.ERROR_CREDENCIALES;
            default -> throw new IllegalArgumentException("Mensaje de login no contemplado: " + mensaje);
        };
    }
}
