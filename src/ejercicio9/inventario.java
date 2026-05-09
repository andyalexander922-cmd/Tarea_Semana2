package ejercicio9;

public class inventario {

    String nombre;
    int stockActual;
    int stockMinimo;
    double precioUnitario;

    public inventario(String nombre, int stockActual,
            int stockMinimo, double precioUnitario) {

        this.nombre = nombre;
        this.stockActual = stockActual;
        this.stockMinimo = stockMinimo;
        this.precioUnitario = precioUnitario;
    }

    public String getNombre() {
        return nombre;
    }

    public int getStockActual() {
        return stockActual;
    }

    public void setStockActual(int stockActual) {
        this.stockActual = stockActual;
    }

    public int getStockMinimo() {
        return stockMinimo;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    @Override
    public String toString() {

        return "Nombre: " + nombre
                + " | Stock: " + stockActual
                + " | Minimo: " + stockMinimo
                + " | Precio: $" + precioUnitario;
    }
}
