package campeonato;

import java.util.ArrayList;
import java.util.HashMap;

public class Campeonato {
    private ArrayList<Equipo> lista = new ArrayList<>();
    private HashMap<String, Equipo> mapa = new HashMap<>();

    public boolean registrarEquipo(String nombre) {
        if (nombre == null || nombre.isBlank() || mapa.containsKey(nombre)) {
            return false;
        }
        Equipo eq = new Equipo(nombre);
        lista.add(eq);
        mapa.put(nombre, eq);
        return true;
    }

    public boolean registrarPartido(String local, int golesLocal, String visita, int golesVisita) {
        if (!mapa.containsKey(local) || !mapa.containsKey(visita)) {
            return false;
        }
        if (local.equals(visita) || golesLocal < 0 || golesVisita < 0) {
            return false;
        }
        mapa.get(local).registrarResultado(golesLocal, golesVisita);
        mapa.get(visita).registrarResultado(golesVisita, golesLocal);
        return true;
    }

    public Equipo lider() {
        if (lista.isEmpty()) {
            return null;
        }
        Equipo mejor = lista.get(0);
        for (int i = 1; i < lista.size(); i++) {
            Equipo actual = lista.get(i);
            if (actual.puntos() > mejor.puntos()) {
                mejor = actual;
            } else if (actual.puntos() == mejor.puntos() && actual.diferencia() > mejor.diferencia()) {
                mejor = actual;
            }
        }
        return mejor;
    }

    public String tabla() {
        if (lista.isEmpty()) {
            return "Todavia no hay equipos.";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < lista.size(); i++) {
            sb.append(lista.get(i).toString());
            if (i < lista.size() - 1) {
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}
