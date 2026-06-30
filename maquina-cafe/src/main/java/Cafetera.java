public class Cafetera {

    private int cantidadCafe;

    public Cafetera(int cantidadCafe) {
        this.cantidadCafe = cantidadCafe;
    }

    public void setCantidaDeCafe(int cantidadCafe) {
        this.cantidadCafe = cantidadCafe;
    }

    public int getCantidadCafe() {
        return cantidadCafe;
    }

    // Retorna true si hay suficiente café disponible
    public boolean hasCafe(int cantidad) {
        return cantidadCafe >= cantidad;
    }

    // Descuenta el café servido
    public void giveCafe(int cantidad) {
        this.cantidadCafe -= cantidad;
    }
}
