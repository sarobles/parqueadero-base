package parqueadero.modelo;

public class Carro extends Vehiculo {

    public Carro(String placa) {
        super(placa, "CARRO");
    }

    @Override
    public double getTarifaHora() {
        return 4000;
    }

    @Override
    public int getCupoMaximo() {
        return 2;
    }

    @Override
    public String getEtiquetaReporte() {
        return "Carros";
    }
}