package modelo;

public class Laptop extends EquipoReparacion {

    private boolean esGamer;
    private boolean requiereRepuestoImportado;

    public Laptop(String nombreCliente, String fallaReportada, Urgencia urgencia, int horasManoObra,
            boolean respaldoDatos, boolean limpiezaInterna, boolean esGamer, boolean requiereRepuestoImportado) {
        super(nombreCliente, fallaReportada, urgencia, horasManoObra, respaldoDatos, limpiezaInterna);
        setEsGamer(esGamer);
        setRequiereRepuestoImportado(requiereRepuestoImportado);
    }

    @Override
    public double calcularPresupuesto() {
        double precioHora = 350;
        if (esGamer) {
            precioHora = 500;
        }
        double subtotal = getHorasManoObra() * precioHora;
        if (requiereRepuestoImportado) {
            subtotal += 1200;
        }
        return calcularTotal(subtotal);
    }

    @Override
    public String getEspecificacionTecnica() {
        String texto = "Normal";
        if (esGamer) {
            texto = "Gamer";
        }
        if (requiereRepuestoImportado) {
            texto += " - Repuesto importado";
        }
        return texto;
    }

    @Override
    public String getTipo() {
        return "Laptop";
    }

    public boolean isEsGamer() {
        return esGamer;
    }

    public void setEsGamer(boolean esGamer) {
        this.esGamer = esGamer;
    }

    public boolean isRequiereRepuestoImportado() {
        return requiereRepuestoImportado;
    }

    public void setRequiereRepuestoImportado(boolean requiereRepuestoImportado) {
        this.requiereRepuestoImportado = requiereRepuestoImportado;
    }
}
