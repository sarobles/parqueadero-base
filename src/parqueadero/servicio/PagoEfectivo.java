package parqueadero.servicio;

public class PagoEfectivo implements MedioPago {

    private double total = 0;

    @Override
    public String getNombre() {
        return "EFECTIVO";
    }

    @Override
    public String getEtiquetaCierre() {
        return "Efectivo";
    }

    @Override
    public Caja.Pago procesar(double valor) {
        total = total + valor;
        return new Caja.Pago(true, valor, "");
    }

    @Override
    public double getTotal() {
        return total;
    }

    @Override
    public void reiniciar() {
        total = 0;
    }
}