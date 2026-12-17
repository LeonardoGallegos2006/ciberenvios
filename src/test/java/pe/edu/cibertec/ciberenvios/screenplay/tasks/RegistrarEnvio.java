package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Envio;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.RegistroPage;

import java.util.Map;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.actions.Click.on;
import static net.serenitybdd.screenplay.actions.Enter.theValue;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegistrarEnvio implements Task {

    private final Map<String, String> datos;

    public RegistrarEnvio(Map<String, String> datos) {
        this.datos = Map.copyOf(datos);
    }

    public static RegistrarEnvio con(Map<String, String> datos) {
        return instrumented(RegistrarEnvio.class, datos);
    }

    @Override
    @Step("{0} registra un envío con los datos indicados")
    public <T extends Actor> void performAs(T actor) {
        String ciudad = valor("destino");
        Target opcionDestino = RegistroPage.opcionDestino(ciudad);
        actor.attemptsTo(
                WaitUntil.the(InicioPage.ENVIAR_PAQUETE, isVisible()).forNoMoreThan(10).seconds(),
                on(InicioPage.ENVIAR_PAQUETE),
                WaitUntil.the(RegistroPage.DESTINO, isVisible()).forNoMoreThan(10).seconds(),
                on(RegistroPage.DESTINO),
                WaitUntil.the(opcionDestino, isVisible()).forNoMoreThan(10).seconds(),
                on(opcionDestino),
                theValue(valor("peso")).into(RegistroPage.PESO),
                OcultarTeclado.siEstaVisible(),
                on(servicioElegido()),
                on(RegistroPage.CONTINUAR),
                WaitUntil.the(RegistroPage.DESTINATARIO, isVisible()).forNoMoreThan(10).seconds(),
                theValue(valor("destinatario")).into(RegistroPage.DESTINATARIO),
                theValue(valor("dni")).into(RegistroPage.DNI),
                theValue(valor("celular")).into(RegistroPage.CELULAR),
                on(entregaElegida()),
                WaitUntil.the(RegistroPage.DIRECCION, isVisible()).forNoMoreThan(10).seconds(),
                theValue(valor("direccion")).into(RegistroPage.DIRECCION),
                OcultarTeclado.siEstaVisible(),
                on(RegistroPage.CONTINUAR),
                WaitUntil.the(RegistroPage.CUPON, isVisible()).forNoMoreThan(10).seconds(),
                theValue(valor("cupon")).into(RegistroPage.CUPON),
                OcultarTeclado.siEstaVisible(),
                on(RegistroPage.APLICAR_CUPON),
                WaitUntil.the(RegistroPage.CUPON_APLICADO, isVisible()).forNoMoreThan(10).seconds(),
                on(pagoElegido()),
                on(RegistroPage.CONTINUAR),
                WaitUntil.the(RegistroPage.ACEPTAR_CONFIRMACION, isVisible()).forNoMoreThan(10).seconds(),
                on(RegistroPage.ACEPTAR_CONFIRMACION),
                WaitUntil.the(ConstanciaPage.CODIGO, isVisible()).forNoMoreThan(15).seconds()
        );

        actor.remember(Envio.CODIGO_MEMORIA, Envio.codigoConstancia());
    }

    private String valor(String clave) {
        String valor = datos.get(clave);
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("Falta el dato obligatorio: " + clave);
        }
        return valor;
    }

    private Target servicioElegido() {
        return switch (valor("servicio")) {
            case "Exprés" -> RegistroPage.SERVICIO_EXPRES;
            case "Estándar" -> RegistroPage.SERVICIO_ESTANDAR;
            default -> throw new IllegalArgumentException("Servicio no contemplado: " + valor("servicio"));
        };
    }

    private Target entregaElegida() {
        return switch (valor("entrega")) {
            case "Entrega a domicilio" -> RegistroPage.ENTREGA_DOMICILIO;
            case "Recojo en agencia" -> RegistroPage.ENTREGA_AGENCIA;
            default -> throw new IllegalArgumentException("Tipo de entrega no contemplado: " + valor("entrega"));
        };
    }

    private Target pagoElegido() {
        return switch (valor("pago")) {
            case "Yape" -> RegistroPage.PAGO_YAPE;
            case "Tarjeta" -> RegistroPage.PAGO_TARJETA;
            case "Efectivo", "Efectivo en agencia" -> RegistroPage.PAGO_EFECTIVO;
            default -> throw new IllegalArgumentException("Método de pago no contemplado: " + valor("pago"));
        };
    }
}
