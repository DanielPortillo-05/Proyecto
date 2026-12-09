package modelo;

public abstract class EquipoReparacion {

    private static int contador = 101;

    private final String codigoOrden;
    private String nombreCliente;
    private String fallaReportada;
    private Estado estado;
    private Urgencia urgencia;
    private int horasManoObra;
    private boolean respaldoDatos;
    private boolean limpiezaInterna;

    public EquipoReparacion(String nombreCliente, String fallaReportada, Urgencia urgencia,
            int horasManoObra, boolean respaldoDatos, boolean limpiezaInterna) {
        setNombreCliente(nombreCliente);
        setFallaReportada(fallaReportada);
        setUrgencia(urgencia);
        setHorasManoObra(horasManoObra);
        setRespaldoDatos(respaldoDatos);
        setLimpiezaInterna(limpiezaInterna);
        estado = Estado.RECIBIDO;
        codigoOrden = "ORD-" + contador;
        contador++;
    }

    public abstract double calcularPresupuesto();

    public abstract String getEspecificacionTecnica();

    public abstract String getTipo();

    protected double calcularTotal(double subtotal) {
        if (urgencia == Urgencia.GARANTIA) {
            return 0;
        }
        if (respaldoDatos) {
            subtotal += 200;
        }
        if (limpiezaInterna) {
            subtotal += 150;
        }
        if (urgencia == Urgencia.PRIORITARIO) {
            subtotal = subtotal * 1.25;
        }
        return subtotal;
    }

    public void avanzarEstado() {
        if (estado == Estado.RECIBIDO) {
            estado = Estado.EN_DIAGNOSTICO;
        } else if (estado == Estado.EN_DIAGNOSTICO) {
            estado = Estado.LISTO_ENTREGA;
        }
    }

    public String getCodigoOrden() {
        return codigoOrden;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        if (nombreCliente == null || nombreCliente.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente es obligatorio");
        }
        this.nombreCliente = nombreCliente;
    }

    public String getFallaReportada() {
        return fallaReportada;
    }

    public void setFallaReportada(String fallaReportada) {
        if (fallaReportada == null || fallaReportada.trim().length() < 5) {
            throw new IllegalArgumentException("La falla debe tener mínimo 5 caracteres");
        }
        this.fallaReportada = fallaReportada;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        if (estado == null) {
            throw new IllegalArgumentException("Estado no válido");
        }
        this.estado = estado;
    }

    public Urgencia getUrgencia() {
        return urgencia;
    }

    public void setUrgencia(Urgencia urgencia) {
        if (urgencia == null) {
            throw new IllegalArgumentException("Urgencia no válida");
        }
        this.urgencia = urgencia;
    }

    public int getHorasManoObra() {
        return horasManoObra;
    }

    public void setHorasManoObra(int horasManoObra) {
        if (horasManoObra < 1 || horasManoObra > 40) {
            throw new IllegalArgumentException("Las horas deben ser entre 1 y 40");
        }
        this.horasManoObra = horasManoObra;
    }

    public boolean isRespaldoDatos() {
        return respaldoDatos;
    }

    public void setRespaldoDatos(boolean respaldoDatos) {
        this.respaldoDatos = respaldoDatos;
    }

    public boolean isLimpiezaInterna() {
        return limpiezaInterna;
    }

    public void setLimpiezaInterna(boolean limpiezaInterna) {
        this.limpiezaInterna = limpiezaInterna;
    }
}
