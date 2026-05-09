package ejercicio10;

public class pedidos {
    String cliente;
    String plato;
    int cantidad;
    double precioUnitario;
    double total;
    boolean descuentoAplicado; 

    public pedidos(String cliente, String plato, int cantidad, double precioUnitario) {
        this.cliente = cliente;
        this.plato = plato;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.total = calcularTotal();
    }

    private double calcularTotal() {
        double subtotal = cantidad * precioUnitario;
        if (subtotal > 50) {
            descuentoAplicado = true;
            return subtotal * 0.90;
        }
        descuentoAplicado = false;
        return subtotal;
    }

    public double getTotal() { return total; }

    @Override
    public String toString() {
        String mensajeDcto = descuentoAplicado ? " (Se aplico 10% de descuento)" : " (Sin descuento)";
        return "Cliente: " + cliente + " | Plato: " + plato + " | Total: $" + total + mensajeDcto;
    }
}
