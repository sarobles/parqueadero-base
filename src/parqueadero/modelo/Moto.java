package parqueadero.modelo;

public class Moto extends Vehiculo {

    public Moto(String placa) {
        super(placa, "MOTO");
    }

    @Override
    public double getTarifaHora() {
        return 2000;
    }

    @Override
    public int getCupoMaximo() {
        return 3;
    }

    @Override
    public String getEtiquetaReporte() {
        return "Motos";
    }
}