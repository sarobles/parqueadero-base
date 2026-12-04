package parqueadero.servicio;

import java.util.List;
import java.util.Locale;
import parqueadero.modelo.Registro;

public interface ReporteMensual {
    void imprimir(List<Registro> registros);
}