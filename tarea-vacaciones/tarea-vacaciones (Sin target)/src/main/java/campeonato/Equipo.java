package campeonato;

public class Equipo {
    public static final int PUNTOS_VICTORIA = 3;
    public static final int PUNTOS_EMPATE = 1;

    private String nombre = "Sin nombre";
    private int jugados;
    private int ganados;
    private int empatados;
    private int perdidos;
    private int golesFavor;
    private int golesContra;

    public Equipo(String nombre) {
        if (nombre != null && !nombre.isBlank()) {
            this.nombre = nombre;
        }
    }

    public void registrarResultado(int golesPropios, int golesRival) {
        jugados++;
        golesFavor += golesPropios;
        golesContra += golesRival;
        if (golesPropios > golesRival) {
            ganados++;
        } else if (golesPropios == golesRival) {
            empatados++;
        } else {
            perdidos++;
        }
    }

    public int puntos() {
        return ganados * PUNTOS_VICTORIA + empatados * PUNTOS_EMPATE;
    }

    public int diferencia() {
        return golesFavor - golesContra;
    }

    public String getNombre() {
        return nombre;
    }

    public int getJugados() {
        return jugados;
    }

    @Override
    public String toString() {
        int dif = diferencia();
        String difStr = dif > 0 ? "+" + dif : String.valueOf(dif);
        return nombre + " " + puntos() + " pts (" + ganados + "G " + empatados + "E " + perdidos + "P), dif " + difStr;
    }
}
