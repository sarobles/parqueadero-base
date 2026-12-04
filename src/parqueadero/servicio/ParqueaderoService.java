package parqueadero.servicio;

import java.time.Duration;
import java.time.LocalDateTime;

import parqueadero.modelo.Cliente;
import parqueadero.modelo.Registro;
import parqueadero.modelo.Vehiculo;
import parqueadero.notificacion.Notificador;
import parqueadero.repositorio.Repositorio;

public class ParqueaderoService {

    private final Repositorio repositorio;
    private final Notificador notificador;
    private final CalculadoraTarifa calculadora;
    private final Caja caja;
    private final ImpresorTiquete impresor;
    private final ReporteMensual reporte;

    public ParqueaderoService(Repositorio repositorio, Notificador notificador,
                              CalculadoraTarifa calculadora, Caja caja,
                              ImpresorTiquete impresor, ReporteMensual reporte) {
        this.repositorio = repositorio;
        this.notificador = notificador;
        this.calculadora = calculadora;
        this.caja = caja;
        this.impresor = impresor;
        this.reporte = reporte;
    }

    public void registrarEntrada(Vehiculo vehiculo, Cliente cliente, LocalDateTime hora) {
        String identificador = vehiculo.getIdentificador();

        int cupos;
        switch (vehiculo.getTipo()) {
            case "CARRO":
                cupos = 2;
                break;
            case "MOTO":
                cupos = 3;
                break;
            case "BICICLETA":
                cupos = 5;
                break;
            default:
                System.out.println("Tipo de vehiculo no soportado: " + vehiculo.getTipo());
                return;
        }

        if (repositorio.contarActivosPorTipo(vehiculo.getTipo()) >= cupos) {
            System.out.println("No hay cupo para " + vehiculo.getTipo() + " (" + identificador + ")");
            System.out.println();
            return;
        }

        Registro registro = new Registro();
        registro.identificador = identificador;
        registro.tipo = vehiculo.getTipo();
        registro.cliente = cliente;
        registro.horaEntrada = hora;
        registro.activo = true;
        repositorio.guardar(registro);

        impresor.imprimirEntrada(vehiculo.getTipo(), identificador, cliente.getNombre(), hora);
    }

    public void registrarSalida(String identificador, LocalDateTime hora, String medioPago) {
        Registro registro = repositorio.buscarActivo(identificador);
        if (registro == null) {
            System.out.println("No se encontro el vehiculo " + identificador);
            System.out.println();
            return;
        }

        CalculadoraTarifa.Resultado calculo = calculadora.calcular(registro, hora);
        Caja.Pago pago = caja.procesar(medioPago, calculo.valor);
        if (!pago.valido) {
            System.out.println("Medio de pago no valido: " + medioPago);
            System.out.println();
            return;
        }

        if (!calculo.esMensualidad) {
            registro.cliente.pagar(pago.valorFinal);
        }

        registro.horaSalida = hora;
        registro.valor = pago.valorFinal;
        registro.medioPago = medioPago;
        registro.activo = false;

        impresor.imprimirSalida(registro.tipo, registro.identificador, registro.cliente.getNombre(),
                registro.horaEntrada, hora, calculo.horas, pago.valorFinal,
                calculo.esMensualidad, medioPago, pago.referencia);

        if (registro.cliente.getCorreo() != null) {
            notificador.enviar(registro.cliente.getCorreo(), "Salida registrada",
                    "Su vehiculo " + registro.identificador + " salio a las " + hora.toLocalTime() + ".");
        }
        System.out.println();
    }

    public void cerrarCaja() {
        caja.imprimirCierre();
    }

    public void generarReporteMensual() {
        reporte.imprimir(repositorio.listar());
    }

    public void enviarCorreoPromocional(String mensaje) {
        for (Registro r : repositorio.listar()) {
            if (r.cliente.getCorreo() != null) {
                notificador.enviar(r.cliente.getCorreo(), "Promocion", mensaje);
            }
        }
        System.out.println();
    }
}