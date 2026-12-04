package parqueadero.servicio;

import java.time.Duration;
import java.time.LocalDateTime;
import parqueadero.modelo.ClienteMensualidad;
import parqueadero.modelo.Registro;

public class CalculadoraTarifaImpl implements CalculadoraTarifa {

    @Override
    public Resultado calcular(Registro registro, LocalDateTime horaSalida) {
        long minutos = Duration.between(registro.horaEntrada, horaSalida).toMinutes();
        long horas = minutos / 60;
        if (minutos % 60 != 0) {
            horas = horas + 1;
        }

        double valor;
        if (registro.tipo.equals("CARRO")) {
            valor = horas * 4000;
        } else if (registro.tipo.equals("MOTO")) {
            valor = horas * 2000;
        } else if (registro.tipo.equals("BICICLETA")) {
            valor = horas * 500;
        } else {
            valor = 0;
        }

        if (registro.cliente.isEstudiante()) {
            valor = valor - (valor * 0.10);
        }

        boolean esMensualidad = registro.cliente instanceof ClienteMensualidad;
        if (esMensualidad) {
            valor = 0;
        }

        return new Resultado(horas, valor, esMensualidad);
    }
}