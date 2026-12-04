package parqueadero.app;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import parqueadero.modelo.Bicicleta;
import parqueadero.modelo.Carro;
import parqueadero.modelo.Cliente;
import parqueadero.modelo.ClienteMensualidad;
import parqueadero.modelo.Moto;
import parqueadero.modelo.TipoVehiculo;
import parqueadero.roles.Administrador;
import parqueadero.roles.Taquillero;
import parqueadero.repositorio.Repositorio;
import parqueadero.repositorio.RepositorioMemoria;
import parqueadero.notificacion.Notificador;
import parqueadero.notificacion.NotificadorCorreo;
import parqueadero.servicio.Caja;
import parqueadero.servicio.CajaMemoria;
import parqueadero.servicio.CalculadoraTarifa;
import parqueadero.servicio.CalculadoraTarifaImpl;
import parqueadero.servicio.ImpresorTiquete;
import parqueadero.servicio.ImpresorTiqueteImpl;
import parqueadero.servicio.MedioPago;
import parqueadero.servicio.PagoEfectivo;
import parqueadero.servicio.PagoNequi;
import parqueadero.servicio.PagoTarjeta;
import parqueadero.servicio.ParqueaderoService;
import parqueadero.servicio.ReporteMensual;
import parqueadero.servicio.ReporteMensualImpl;

public class Main {

    public static void main(String[] args) {
        List<TipoVehiculo> tipos = new ArrayList<>();
        tipos.add(new Carro("SIN-PLACA"));
        tipos.add(new Moto("SIN-PLACA"));
        tipos.add(new Bicicleta("SIN-FICHA"));

        List<MedioPago> medios = new ArrayList<>();
        medios.add(new PagoEfectivo());
        medios.add(new PagoTarjeta());
        medios.add(new PagoNequi());

        Repositorio repositorio = new RepositorioMemoria();
        Notificador notificador = new NotificadorCorreo();
        CalculadoraTarifa calculadora = new CalculadoraTarifaImpl();
        Caja caja = new CajaMemoria(medios);
        ImpresorTiquete impresor = new ImpresorTiqueteImpl();
        ReporteMensual reporte = new ReporteMensualImpl(tipos);

        ParqueaderoService servicio = new ParqueaderoService(repositorio, notificador, calculadora, caja, impresor, reporte);
        Taquillero taquillero = new Taquillero("Pedro", servicio);
        Administrador administrador = new Administrador("Laura", servicio);

        Cliente ana = new Cliente("Ana Gomez", "ana@correo.com", false);
        Cliente luis = new Cliente("Luis Rios", null, true);
        Cliente marta = new ClienteMensualidad("Marta Lopez", "marta@correo.com");
        Cliente jorge = new Cliente("Jorge Perez", null, false);

        taquillero.registrarEntrada(new Carro("ABC123"), ana, LocalDateTime.of(2026, 11, 27, 8, 0));
        taquillero.registrarEntrada(new Moto("XYZ98F"), luis, LocalDateTime.of(2026, 11, 27, 8, 15));
        taquillero.registrarEntrada(new Bicicleta("B-07"), luis, LocalDateTime.of(2026, 11, 27, 8, 30));
        taquillero.registrarEntrada(new Carro("DEF456"), marta, LocalDateTime.of(2026, 11, 27, 9, 0));
        taquillero.registrarEntrada(new Carro("GHI789"), jorge, LocalDateTime.of(2026, 11, 27, 9, 10));

        taquillero.registrarSalida("ABC123", LocalDateTime.of(2026, 11, 27, 10, 20), "EFECTIVO");
        taquillero.registrarSalida("XYZ98F", LocalDateTime.of(2026, 11, 27, 9, 0), "NEQUI");
        taquillero.registrarSalida("B-07", LocalDateTime.of(2026, 11, 27, 12, 0), "TARJETA");
        taquillero.registrarSalida("DEF456", LocalDateTime.of(2026, 11, 27, 17, 0), "EFECTIVO");
        taquillero.registrarSalida("ZZZ000", LocalDateTime.of(2026, 11, 27, 17, 5), "EFECTIVO");

        administrador.cerrarCaja();
        administrador.generarReporteMensual();
        administrador.enviarCorreoPromocional("Este fin de semana la primera hora es gratis.");
    }
}