package almacen;

public class Caja {
    private String codigo;
    private double pesoKg = 0.0;

    public Caja(String codigo, double pesoKg) {
        this.codigo = codigo;
        setPesoKg(pesoKg);
    }

    public String getCodigo() {
        return codigo;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        if (pesoKg > 0) {
            this.pesoKg = pesoKg;
        }
    }

    @Override
    public String toString() {
        return codigo + " (" + pesoKg + " kg)";
    }
}
