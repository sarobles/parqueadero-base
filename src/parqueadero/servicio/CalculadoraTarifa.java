package parqueadero.servicio;

import java.time.LocalDateTime;
import java.util.List;
import parqueadero.modelo.Registro;

public interface CalculadoraTarifa {
    Resultado calcular(Registro registro, LocalDateTime horaSalida);

    static class Resultado {
        public final long horas;
        public final double valor;
        public final boolean esMensualidad;

        public Resultado(long horas, double valor, boolean esMensualidad) {
            this.horas = horas;
            this.valor = valor;
            this.esMensualidad = esMensualidad;
        }
    }
}