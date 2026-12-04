package parqueadero.servicio;

import java.time.LocalDateTime;
import java.util.List;
import parqueadero.modelo.Registro;

public interface ImpresorTiquete {
    void imprimirEntrada(String tipo, String identificador, String nombreCliente, LocalDateTime hora);
    void imprimirSalida(String tipo, String identificador, String nombreCliente,
            LocalDateTime horaEntrada, LocalDateTime horaSalida, long horas, double valor,
            boolean esMensualidad, String medioPago, String referencia);
}