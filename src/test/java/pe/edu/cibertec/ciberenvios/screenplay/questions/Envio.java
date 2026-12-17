package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

public class Envio {

    public static final String CODIGO_MEMORIA = "codigoConstancia";

    public static Question<String> codigoConstancia() {
        return Text.of(ConstanciaPage.CODIGO).describedAs("el código de la constancia");
    }

    public static Question<String> montoConstancia() {
        return Text.of(ConstanciaPage.MONTO).describedAs("el monto de la constancia");
    }

    public static Question<String> estado() {
        return Text.of(DetallePage.ESTADO).describedAs("el estado del envío");
    }

    public static Question<String> codigoDetalle() {
        return Text.of(DetallePage.CODIGO).describedAs("el código del envío en el detalle");
    }

    public static Question<String> mensajeDeAnulacion() {
        return Text.of(DetallePage.ERROR_ANULACION).describedAs("el mensaje de anulación");
    }

    public static Question<Boolean> mapaVisible() {
        return actor -> DetallePage.MAPA.resolveFor(actor).isVisible();
    }
}
