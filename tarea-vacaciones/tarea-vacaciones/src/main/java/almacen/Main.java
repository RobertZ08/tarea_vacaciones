package almacen;

public class Main {
    public static void main(String[] args) {
        Almacen a = new Almacen();
        System.out.println(a.agregar(new Caja("C1", 12.5)));
        System.out.println(a.agregar(new Caja("C2", -3)));
        System.out.println(a.agregar(new Caja("C1", 5)));
        System.out.println(a.agregar(new Caja("C3", 3.0)));
        System.out.println(a.agregar(new Caja("C4", 1.0)));
        System.out.println(a.cantidad());
        System.out.println(a.pesoTotal());
        System.out.println(a.buscar("C2"));
        System.out.println(a.buscar("C9"));
    }
}
