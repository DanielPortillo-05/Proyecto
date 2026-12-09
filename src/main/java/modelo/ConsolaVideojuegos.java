package modelo;

public class ConsolaVideojuegos extends EquipoReparacion {

    private int cantidadControles;

    public ConsolaVideojuegos(String nombreCliente, String fallaReportada, Urgencia urgencia, int horasManoObra,
            boolean respaldoDatos, boolean limpiezaInterna, int cantidadControles) {
        super(nombreCliente, fallaReportada, urgencia, horasManoObra, respaldoDatos, limpiezaInterna);
        setCantidadControles(cantidadControles);
    }

    @Override
    public double calcularPresupuesto() {
        double subtotal = getHorasManoObra() * 300 + cantidadControles * 150;
        return calcularTotal(subtotal);
    }

    @Override
    public String getEspecificacionTecnica() {
        return "Controles: " + cantidadControles;
    }

    @Override
    public String getTipo() {
        return "Consola de Videojuegos";
    }

    public int getCantidadControles() {
        return cantidadControles;
    }

    public void setCantidadControles(int cantidadControles) {
        if (cantidadControles < 0 || cantidadControles > 4) {
            throw new IllegalArgumentException("Los controles deben ser entre 0 y 4");
        }
        this.cantidadControles = cantidadControles;
    }
}
