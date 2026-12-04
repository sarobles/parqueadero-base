package parqueadero.modelo;

public class Bicicleta extends Vehiculo {

    private String codigoFicha;

    public Bicicleta(String codigoFicha) {
        super(null, "BICICLETA");
        this.codigoFicha = codigoFicha;
    }

    @Override
    public String getPlaca() {
        return null;
    }

    public String getCodigoFicha() {
        return codigoFicha;
    }

    @Override
    public String getIdentificador() {
        return codigoFicha;
    }

    @Override
    public double getTarifaHora() {
        return 500;
    }

    @Override
    public int getCupoMaximo() {
        return 5;
    }

    @Override
    public String getEtiquetaReporte() {
        return "Bicicletas";
    }
}