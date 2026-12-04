package parqueadero.servicio;

import java.time.LocalDateTime;
import java.util.Locale;

public class ImpresorTiqueteImpl implements ImpresorTiquete {

    @Override
    public void imprimirEntrada(String tipo, String identificador, String nombreCliente, LocalDateTime hora) {
        System.out.println("==============================");
        System.out.println("     PARQUEADERO EL PARQUE");
        System.out.println("      TIQUETE DE ENTRADA");
        System.out.println("==============================");
        System.out.println("Vehiculo: " + tipo + " " + identificador);
        System.out.println("Cliente:  " + nombreCliente);
        System.out.println("Entrada:  " + hora.toLocalTime());
        System.out.println("==============================");
        System.out.println();
    }

    @Override
    public void imprimirSalida(String tipo, String identificador, String nombreCliente,
            LocalDateTime horaEntrada, LocalDateTime horaSalida, long horas, double valor,
            boolean esMensualidad, String medioPago, String referencia) {
        System.out.println("==============================");
        System.out.println("     PARQUEADERO EL PARQUE");
        System.out.println("      TIQUETE DE SALIDA");
        System.out.println("==============================");
        System.out.println("Vehiculo: " + tipo + " " + identificador);
        System.out.println("Cliente:  " + nombreCliente);
        System.out.println("Entrada:  " + horaEntrada.toLocalTime());
        System.out.println("Salida:   " + horaSalida.toLocalTime());
        System.out.println("Tiempo:   " + horas + " h");
        if (esMensualidad) {
            System.out.println("Valor:    Mensualidad");
        } else {
            System.out.println("Valor:    " + formatear(valor));
        }
        System.out.println("Pago:     " + medioPago);
        if (!referencia.equals("")) {
            System.out.println("Ref.:     " + referencia);
        }
        System.out.println("==============================");
    }

    private String formatear(double valor) {
        return String.format(Locale.ROOT, "$%,.0f", valor).replace(',', '.');
    }
}