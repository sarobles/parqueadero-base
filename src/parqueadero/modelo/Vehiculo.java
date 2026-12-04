package parqueadero.modelo;

public abstract class Vehiculo implements TipoVehiculo {

    protected String placa;
    protected String tipo;

    public Vehiculo(String placa, String tipo) {
        this.placa = placa;
        this.tipo = tipo;
    }

    public String getPlaca() {
        return placa;
    }

    public String getTipo() {
        return tipo;
    }

    public String getIdentificador() {
        return placa;
    }

    @Override
    public String getNombre() {
        return tipo;
    }
}