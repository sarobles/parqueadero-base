package parqueadero.servicio;

public interface MedioPago {
    String getNombre();
    Caja.Pago procesar(double valor);
    String getEtiquetaCierre();
    double getTotal();
    void reiniciar();
}