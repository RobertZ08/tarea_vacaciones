package clinica;

public class Main07 {
    public static void main(String[] args) {
        Paciente sofia = new Paciente("0801234567", "Sofia Mora", 30);
        Paciente mateo = new Paciente("1712345678", "Mateo Vega", 9);

        sofia.setEdad(-5);
        sofia.setNombre("   ");

        System.out.println(sofia);
        System.out.println(mateo);
        System.out.println(Paciente.esCedulaValida("0801234567"));
        System.out.println(Paciente.esCedulaValida("12345"));
        System.out.println(Paciente.esCedulaValida("08012345A7"));
        System.out.println(Cita.calcularCosto(sofia));
        System.out.println(Cita.calcularCosto(mateo));

        Cita c1 = new Cita(1, mateo.getCedula(), 9, Cita.calcularCosto(mateo));
        System.out.println(c1);
    }
}
