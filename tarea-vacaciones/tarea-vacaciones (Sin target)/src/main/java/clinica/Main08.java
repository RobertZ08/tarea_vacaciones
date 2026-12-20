package clinica;

public class Main08 {
    public static void main(String[] args) {
        Consultorio c = new Consultorio();
        System.out.println(c.registrarPaciente("0801234567", "Sofia Mora", 30));
        System.out.println(c.registrarPaciente("1712345678", "Mateo Vega", 9));
        System.out.println(c.registrarPaciente("0801234567", "Otra Persona", 20));
        System.out.println(c.registrarPaciente("123", "Luis", 40));
        System.out.println(c.agendar("0801234567", 9));
        System.out.println(c.agendar("1712345678", 10));
        System.out.println(c.agendar("1712345678", 9));
        System.out.println(c.agendar("9999999999", 11));
        System.out.println(c.agendar("0801234567", 17));
        System.out.println(c.agendar("0801234567", 8));
        System.out.println(c.cancelar(2));
        System.out.println(c.cancelar(2));
        System.out.println(c.agendar("1712345678", 10));
        System.out.println(c.agendaDelDia());
    }
}
