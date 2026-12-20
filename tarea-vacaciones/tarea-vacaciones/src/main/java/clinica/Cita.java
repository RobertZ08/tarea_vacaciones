package clinica;

public class Cita {
    public static final double COSTO_CONSULTA = 20.0;

    private int numero;
    private String cedulaPaciente;
    private int hora;
    private double costo;

    public Cita(int numero, String cedulaPaciente, int hora, double costo) {
        this.numero = numero;
        this.cedulaPaciente = cedulaPaciente;
        this.hora = hora;
        this.costo = costo;
    }

    public static double calcularCosto(Paciente paciente) {
        if (paciente.esMenor()) {
            return COSTO_CONSULTA / 2.0;
        }
        return COSTO_CONSULTA;
    }

    public int getNumero() {
        return numero;
    }

    public String getCedulaPaciente() {
        return cedulaPaciente;
    }

    public int getHora() {
        return hora;
    }

    public double getCosto() {
        return costo;
    }

    @Override
    public String toString() {
        return "Cita " + numero + " " + cedulaPaciente + " a las " + hora + "h $" + costo;
    }
}
