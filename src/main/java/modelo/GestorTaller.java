package modelo;

import java.util.ArrayList;

public class GestorTaller {

    private ArrayList<EquipoReparacion> ordenes = new ArrayList<>();

    public void agregarOrden(EquipoReparacion equipo) {
        ordenes.add(equipo);
    }

    public ArrayList<EquipoReparacion> filtrarPorEstado(String estado) {
        ArrayList<EquipoReparacion> lista = new ArrayList<>();
        for (EquipoReparacion e : ordenes) {
            if (estado.equals("TODOS") || e.getEstado().toString().equals(estado)) {
                lista.add(e);
            }
        }
        return lista;
    }

    public double calcularRecaudacion() {
        double total = 0;
        for (EquipoReparacion e : ordenes) {
            total += e.calcularPresupuesto();
        }
        return total;
    }
}
