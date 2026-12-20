package campeonato;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Campeonato camp = new Campeonato();
        int opcion;

        do {
            System.out.println("=== Campeonato interfacultades ===");
            System.out.println("1. Registrar equipo");
            System.out.println("2. Registrar partido");
            System.out.println("3. Ver tabla");
            System.out.println("4. Ver lider");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Nombre del equipo: ");
                    String nombre = sc.nextLine();
                    if (camp.registrarEquipo(nombre)) {
                        System.out.println("Equipo registrado.");
                    } else {
                        System.out.println("No se pudo registrar: nombre vacio o repetido.");
                    }
                }
                case 2 -> {
                    System.out.print("Local: ");
                    String local = sc.nextLine();
                    System.out.print("Goles del local: ");
                    int gLocal = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Visita: ");
                    String visita = sc.nextLine();
                    System.out.print("Goles de la visita: ");
                    int gVisita = sc.nextInt();
                    sc.nextLine();

                    if (camp.registrarPartido(local, gLocal, visita, gVisita)) {
                        System.out.println("Partido registrado.");
                    } else {
                        System.out.println("No se pudo registrar el partido: revisa los equipos y los goles.");
                    }
                }
                case 3 -> System.out.println(camp.tabla());
                case 4 -> {
                    Equipo l = camp.lider();
                    if (l == null) {
                        System.out.println("Todavia no hay equipos.");
                    } else {
                        System.out.println("Lider: " + l);
                    }
                }
                case 0 -> System.out.println("Hasta luego.");
                default -> System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}
