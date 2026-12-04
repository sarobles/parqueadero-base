package parqueadero.servicio;

import java.util.List;
import java.util.Locale;
import parqueadero.modelo.Registro;
import parqueadero.modelo.TipoVehiculo;

public class ReporteMensualImpl implements ReporteMensual {

    private final List<TipoVehiculo> tipos;

    public ReporteMensualImpl(List<TipoVehiculo> tipos) {
        this.tipos = tipos;
    }

    @Override
    public void imprimir(List<Registro> registros) {
        double ingresos = 0;
        for (Registro r : registros) {
            if (!r.activo) {
                ingresos = ingresos + r.valor;
            }
        }
        System.out.println("====== REPORTE MENSUAL =======");
        for (TipoVehiculo tipo : tipos) {
            int cantidad = 0;
            for (Registro r : registros) {
                if (r.tipoVehiculo.getNombre().equals(tipo.getNombre())) {
                    cantidad++;
                }
            }
            System.out.println(String.format(Locale.ROOT, "%-12s%d", tipo.getEtiquetaReporte() + ": ", cantidad));
        }
        System.out.println(String.format(Locale.ROOT, "%-12s%s", "Ingresos: ", formatear(ingresos)));
        System.out.println("==============================");
        System.out.println();
    }

    private String formatear(double valor) {
        return String.format(Locale.ROOT, "$%,.0f", valor).replace(',', '.');
    }
}