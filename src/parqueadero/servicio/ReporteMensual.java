package parqueadero.servicio;

import java.util.List;
import java.util.Locale;

import parqueadero.modelo.Registro;

public class ReporteMensual {

    public void imprimir(List<Registro> registros) {
        int carros = 0;
        int motos = 0;
        int bicicletas = 0;
        int camionetas = 0;
        double ingresos = 0;
        for (Registro r : registros) {
            if (r.tipo.equals("CARRO")) {
                carros++;
            } else if (r.tipo.equals("MOTO")) {
                motos++;
            } else if (r.tipo.equals("BICICLETA")) {
                bicicletas++;
            } else if (r.tipo.equals("CAMIONETA")) {
                camionetas++;
            }
            if (!r.activo) {
                ingresos = ingresos + r.valor;
            }
        }
        System.out.println("====== REPORTE MENSUAL =======");
        System.out.println("Carros:     " + carros);
        System.out.println("Motos:      " + motos);
        System.out.println("Bicicletas: " + bicicletas);
        System.out.println("Camionetas: " + camionetas);
        System.out.println("Ingresos:   " + formatear(ingresos));
        System.out.println("==============================");
        System.out.println();
    }

    private String formatear(double valor) {
        return String.format(Locale.ROOT, "$%,.0f", valor).replace(',', '.');
    }
}
