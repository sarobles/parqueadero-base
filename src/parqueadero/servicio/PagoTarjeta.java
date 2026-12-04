package parqueadero.servicio;

public class PagoTarjeta implements MedioPago {

    private double total = 0;

    @Override
    public String getNombre() {
        return "TARJETA";
    }

    @Override
    public String getEtiquetaCierre() {
        return "Tarjeta";
    }

    @Override
    public Caja.Pago procesar(double valor) {
        double valorConRecargo = valor + (valor * 0.03);
        total = total + valorConRecargo;
        return new Caja.Pago(true, valorConRecargo, "");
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