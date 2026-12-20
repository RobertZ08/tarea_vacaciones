package ej04;

public class Pedido {
    public static final double IVA = 0.15;
    public static final int UMBRAL_DESCUENTO = 10;
    public static final double DESCUENTO = 0.10;

    private String cliente;
    private String producto;
    private int cantidad = 1;
    private double precioUnitario;

    public Pedido(String cliente, String producto, int cantidad, double precioUnitario) {
        this.cliente = cliente;
        this.producto = producto;
        if (cantidad > 0) {
            this.cantidad = cantidad;
        }
        this.precioUnitario = precioUnitario;
    }

    private double redondear(double valor) {
        return Math.round(valor * 100) / 100.0;
    }

    public double subtotal() {
        double sub = cantidad * precioUnitario;
        if (cantidad >= UMBRAL_DESCUENTO) {
            sub = sub * (1 - DESCUENTO);
        }
        return redondear(sub);
    }

    public double iva() {
        return redondear(subtotal() * IVA);
    }

    public double total() {
        return redondear(subtotal() + iva());
    }

    @Override
    public String toString() {
        return cliente + ": " + cantidad + " x " + producto;
    }
}
