public class Azucarero {

    private int cantidadDeAzucar;

    public Azucarero(int cantidadDeAzucar) {
        this.cantidadDeAzucar = cantidadDeAzucar;
    }

    public void setCantidadDeAzucar(int cantidadDeAzucar) {
        this.cantidadDeAzucar = cantidadDeAzucar;
    }

    public int getCantidadAzucar() {
        return cantidadDeAzucar;
    }

    // Retorna true si hay suficiente azúcar disponible
    public boolean hasAzucar(int cantidad) {
        return cantidadDeAzucar >= cantidad;
    }

    // Descuenta el azúcar utilizado
    public void giveAzucar(int cantidad) {
        this.cantidadDeAzucar -= cantidad;
    }
}
