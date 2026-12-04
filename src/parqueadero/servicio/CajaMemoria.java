package parqueadero.servicio;

import java.util.List;
import java.util.Locale;

public class CajaMemoria implements Caja {

    private final List<MedioPago> medios;

    public CajaMemoria(List<MedioPago> medios) {
        this.medios = medios;
    }

    @Override
    public Pago procesar(String medioPago, double valor) {
        for (MedioPago medio : medios) {
            if (medio.getNombre().equals(medioPago)) {
                return medio.procesar(valor);
            }
        }
        return new Pago(false, valor, "");
    }

    @Override
    public void imprimirCierre() {
        double total = 0;
        System.out.println("======= CIERRE DE CAJA =======");
        for (MedioPago medio : medios) {
            double valor = medio.getTotal();
            total = total + valor;
            System.out.println(String.format(Locale.ROOT, "%-10s%s", medio.getEtiquetaCierre() + ": ", formatear(valor)));
        }
        System.out.println(String.format(Locale.ROOT, "%-10s%s", "Total: ", formatear(total)));
        System.out.println("==============================");
        System.out.println();
        for (MedioPago medio : medios) {
            medio.reiniciar();
        }
    }

    private String formatear(double valor) {
        return String.format(Locale.ROOT, "$%,.0f", valor).replace(',', '.');
    }
}