package ej03;

public class Main {
    public static void main(String[] args) {
        Mascota m1 = new Mascota("Max", "perro", 6, 8.5);
        Mascota m2 = new Mascota("Mishi", "gato", 24, 4.0);
        Mascota m3 = new Mascota("Copo", "conejo", 15, 2.2);

        m3.setEdadMeses(400);
        m3.setPesoKg(-2);
        m3.setNombre("   ");

        System.out.println(m1 + " | cachorro: " + m1.esCachorro());
        System.out.println(m2 + " | edad en anios: " + m2.edadEnAnios());
        System.out.println(m3 + " | cachorro: " + m3.esCachorro());
    }
}
