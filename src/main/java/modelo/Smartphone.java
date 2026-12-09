package modelo;

public class Smartphone extends EquipoReparacion {

    private String sistemaOperativo;
    private boolean cambioPantalla;

    public Smartphone(String nombreCliente, String fallaReportada, Urgencia urgencia, int horasManoObra,
            boolean respaldoDatos, boolean limpiezaInterna, String sistemaOperativo, boolean cambioPantalla) {
        super(nombreCliente, fallaReportada, urgencia, horasManoObra, respaldoDatos, limpiezaInterna);
        setSistemaOperativo(sistemaOperativo);
        setCambioPantalla(cambioPantalla);
    }

    @Override
    public double calcularPresupuesto() {
        double subtotal = getHorasManoObra() * 250;
        if (cambioPantalla) {
            subtotal += 1800;
        }
        return calcularTotal(subtotal);
    }

    @Override
    public String getEspecificacionTecnica() {
        if (cambioPantalla) {
            return sistemaOperativo + " - Cambio de pantalla";
        }
        return sistemaOperativo;
    }

    @Override
    public String getTipo() {
        return "Smartphone";
    }

    public String getSistemaOperativo() {
        return sistemaOperativo;
    }

    public void setSistemaOperativo(String sistemaOperativo) {
        if (!"Android".equals(sistemaOperativo) && !"iOS".equals(sistemaOperativo)) {
            throw new IllegalArgumentException("El sistema debe ser Android o iOS");
        }
        this.sistemaOperativo = sistemaOperativo;
    }

    public boolean isCambioPantalla() {
        return cambioPantalla;
    }

    public void setCambioPantalla(boolean cambioPantalla) {
        this.cambioPantalla = cambioPantalla;
    }
}
