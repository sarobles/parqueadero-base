package parqueadero.modelo;

public interface TipoVehiculo {
    String getNombre();
    double getTarifaHora();
    int getCupoMaximo();
    String getEtiquetaReporte();
}