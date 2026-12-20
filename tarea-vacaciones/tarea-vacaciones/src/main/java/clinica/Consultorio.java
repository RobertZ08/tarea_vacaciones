package clinica;

import java.util.ArrayList;
import java.util.HashMap;

public class Consultorio {
    public static final int HORA_PRIMERA = 8;
    public static final int HORA_ULTIMA = 16;

    private ArrayList<Cita> citas = new ArrayList<>();
    private HashMap<String, Paciente> pacientes = new HashMap<>();
    private int siguienteNumero = 1;

    public boolean registrarPaciente(String cedula, String nombre, int edad) {
        if (!Paciente.esCedulaValida(cedula) || pacientes.containsKey(cedula)) {
            return false;
        }
        pacientes.put(cedula, new Paciente(cedula, nombre, edad));
        return true;
    }

    public Cita agendar(String cedula, int hora) {
        Paciente p = pacientes.get(cedula);
        if (p == null || hora < HORA_PRIMERA || hora > HORA_ULTIMA) {
            return null;
        }
        for (Cita c : citas) {
            if (c.getHora() == hora) {
                return null;
            }
        }
        Cita nueva = new Cita(siguienteNumero, cedula, hora, Cita.calcularCosto(p));
        siguienteNumero++;
        citas.add(nueva);
        return nueva;
    }

    public boolean cancelar(int numero) {
        for (int i = 0; i < citas.size(); i++) {
            if (citas.get(i).getNumero() == numero) {
                citas.remove(i);
                return true;
            }
        }
        return false;
    }

    public String agendaDelDia() {
        StringBuilder sb = new StringBuilder();
        for (int hora = HORA_PRIMERA; hora <= HORA_ULTIMA; hora++) {
            Cita encontrada = null;
            for (Cita c : citas) {
                if (c.getHora() == hora) {
                    encontrada = c;
                    break;
                }
            }
            if (encontrada != null) {
                Paciente p = pacientes.get(encontrada.getCedulaPaciente());
                sb.append(hora).append("h: Cita ").append(encontrada.getNumero())
                  .append(" ").append(p.getNombre()).append(" $").append(encontrada.getCosto());
            } else {
                sb.append(hora).append("h: libre");
            }
            if (hora < HORA_ULTIMA) {
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}
