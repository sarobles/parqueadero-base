package parqueadero.servicio;

public class PagoNequi implements MedioPago {

    private double total = 0;
    private int consecutivo = 1000;

    @Override
    public String getNombre() {
        return "NEQUI";
    }

    @Override
    public String getEtiquetaCierre() {
        return "Nequi";
    }

    @Override
    public Caja.Pago procesar(double valor) {
        consecutivo++;
        total = total + valor;
        return new Caja.Pago(true, valor, "NEQUI-" + consecutivo);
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