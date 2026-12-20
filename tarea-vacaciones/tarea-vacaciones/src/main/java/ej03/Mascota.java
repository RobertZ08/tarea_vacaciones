package ej03;

public class Mascota {
    private String nombre = "Sin nombre";
    private String especie;
    private int edadMeses = 0;
    private double pesoKg = 0.0;

    public Mascota(String nombre, String especie, int edadMeses, double pesoKg) {
        setNombre(nombre);
        this.especie = especie;
        setEdadMeses(edadMeses);
        setPesoKg(pesoKg);
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public int getEdadMeses() {
        return edadMeses;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.isBlank()) {
            this.nombre = nombre;
        }
    }

    public void setEdadMeses(int edadMeses) {
        if (edadMeses >= 0 && edadMeses <= 360) {
            this.edadMeses = edadMeses;
        }
    }

    public void setPesoKg(double pesoKg) {
        if (pesoKg > 0 && pesoKg <= 100) {
            this.pesoKg = pesoKg;
        }
    }

    public double edadEnAnios() {
        return edadMeses / 12.0;
    }

    public boolean esCachorro() {
        return edadMeses < 12;
    }

    @Override
    public String toString() {
        return nombre + " (" + especie + ") " + edadMeses + " meses, " + pesoKg + " kg";
    }
}
