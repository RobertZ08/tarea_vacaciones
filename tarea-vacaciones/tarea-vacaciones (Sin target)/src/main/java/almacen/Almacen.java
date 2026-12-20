package almacen;

import java.util.ArrayList;

public class Almacen {
    public static final int CAPACIDAD = 3;

    private ArrayList<Caja> cajas = new ArrayList<>();

    public boolean agregar(Caja c) {
        if (c == null || cajas.size() >= CAPACIDAD || buscar(c.getCodigo()) != null) {
            return false;
        }
        cajas.add(c);
        return true;
    }

    public Caja buscar(String codigo) {
        for (Caja c : cajas) {
            if (c.getCodigo().equals(codigo)) {
                return c;
            }
        }
        return null;
    }

    public int cantidad() {
        return cajas.size();
    }

    public double pesoTotal() {
        double total = 0.0;
        for (Caja c : cajas) {
            total += c.getPesoKg();
        }
        return total;
    }
}
