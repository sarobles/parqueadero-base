package parqueadero.servicio;

public interface Caja {
    Pago procesar(String medioPago, double valor);
    void imprimirCierre();

    class Pago {
        public final boolean valido;
        public final double valorFinal;
        public final String referencia;

        public Pago(boolean valido, double valorFinal, String referencia) {
            this.valido = valido;
            this.valorFinal = valorFinal;
            this.referencia = referencia;
        }
    }
}