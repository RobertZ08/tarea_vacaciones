package clinica;

public class Paciente {
    public static final int EDAD_MENOR = 12;

    private String cedula;
    private String nombre = "Sin nombre";
    private int edad;

    public Paciente(String cedula, String nombre, int edad) {
        this.cedula = cedula;
        setNombre(nombre);
        setEdad(edad);
    }

    public static boolean esCedulaValida(String cedula) {
        if (cedula == null || cedula.length() != 10) {
            return false;
        }
        for (int i = 0; i < cedula.length(); i++) {
            if (!Character.isDigit(cedula.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public String getCedula() {
        return cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.isBlank()) {
            this.nombre = nombre;
        }
    }

    public void setEdad(int edad) {
        if (edad >= 0 && edad <= 120) {
            this.edad = edad;
        }
    }

    public boolean esMenor() {
        return edad < EDAD_MENOR;
    }

    @Override
    public String toString() {
        return cedula + " " + nombre + " (" + edad + " anios)";
    }
}
