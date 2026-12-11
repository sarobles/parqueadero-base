package parqueadero.servicio;

import java.util.Locale;

public class Caja {

    public static class Pago {
        public final boolean valido;
        public final double valorFinal;
        public final String referencia;

        public Pago(boolean valido, double valorFinal, String referencia) {
            this.valido = valido;
            this.valorFinal = valorFinal;
            this.referencia = referencia;
        }
    }

    private double totalEfectivo = 0;
    private double totalTarjeta = 0;
    private double totalNequi = 0;
    private double totalDaviplata = 0;
    private int consecutivoNequi = 1000;
    private int consecutivoDaviplata = 2000;

    public Pago procesar(String medioPago, double valor) {
        switch (medioPago) {
            case "EFECTIVO":
                totalEfectivo = totalEfectivo + valor;
                return new Pago(true, valor, "");
            case "TARJETA":
                double valorConRecargo = valor + (valor * 0.03);
                totalTarjeta = totalTarjeta + valorConRecargo;
                return new Pago(true, valorConRecargo, "");
            case "NEQUI":
                consecutivoNequi++;
                String referencia = "NEQUI-" + consecutivoNequi;
                totalNequi = totalNequi + valor;
                return new Pago(true, valor, referencia);
            case "DAVIPLATA":
                consecutivoDaviplata++;
                String daviplataRef = "DAVIPLATA-" + consecutivoDaviplata;
                totalDaviplata = totalDaviplata + valor;
                return new Pago(true, valor, daviplataRef);
            default:
                return new Pago(false, valor, "");
        }
    }

    public void imprimirCierre() {
        double total = totalEfectivo + totalTarjeta + totalNequi + totalDaviplata;
        System.out.println("======= CIERRE DE CAJA =======");
        System.out.println("Efectivo: " + formatear(totalEfectivo));
        System.out.println("Tarjeta:  " + formatear(totalTarjeta));
        System.out.println("Nequi:    " + formatear(totalNequi));
        System.out.println("Daviplata: " + formatear(totalDaviplata));
        System.out.println("Total:    " + formatear(total));
        System.out.println("==============================");
        System.out.println();
        totalEfectivo = 0;
        totalTarjeta = 0;
        totalNequi = 0;
        totalDaviplata = 0;
    }

    private String formatear(double valor) {
        return String.format(Locale.ROOT, "$%,.0f", valor).replace(',', '.');
    }
}
