package ej04;

public class Main {
    public static void main(String[] args) {
        Pedido p1 = new Pedido("Sofia", "cafe", 4, 1.50);
        Pedido p2 = new Pedido("Luis", "sandwich", 10, 2.00);
        Pedido p3 = new Pedido("Ana", "jugo", 0, 1.25);

        Pedido[] pedidos = {p1, p2, p3};
        for (Pedido p : pedidos) {
            System.out.println(p + " | Subtotal: " + p.subtotal() + " | IVA: " + p.iva() + " | Total: " + p.total());
        }
    }
}
