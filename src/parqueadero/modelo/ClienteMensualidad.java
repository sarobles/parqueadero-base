package parqueadero.modelo;

public class ClienteMensualidad extends Cliente {

    public ClienteMensualidad(String nombre, String correo) {
        super(nombre, correo, false);
    }

    @Override
    public boolean esMensualidad() {
        return true;
    }

    @Override
    public void pagar(double valor) {
        // los clientes con mensualidad no pagan por evento
    }
}
