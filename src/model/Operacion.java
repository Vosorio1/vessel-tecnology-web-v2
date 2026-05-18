package model;

/**
 * Modelo: Operacion (Operaciones/Mantenimiento)
 * Evidencia: AA5-EV03
 */
public class Operacion {
    private int id;
    private String codigoOperacion;
    private String tipoOperacion;
    private String nombreEmbarcacion;
    private String cliente;
    private String descripcion;
    private String fechaInicio;
    private String fechaFinEstimada;
    private String fechaFinReal;
    private String estado;
    private String prioridad;
    private String responsable;
    private double costoEstimado;
    private double costoReal;
    private String ubicacion;
    private String fechaRegistro;

    public Operacion() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCodigoOperacion() { return codigoOperacion; }
    public void setCodigoOperacion(String codigoOperacion) { this.codigoOperacion = codigoOperacion; }

    public String getTipoOperacion() { return tipoOperacion; }
    public void setTipoOperacion(String tipoOperacion) { this.tipoOperacion = tipoOperacion; }

    public String getNombreEmbarcacion() { return nombreEmbarcacion; }
    public void setNombreEmbarcacion(String nombreEmbarcacion) { this.nombreEmbarcacion = nombreEmbarcacion; }

    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(String fechaInicio) { this.fechaInicio = fechaInicio; }

    public String getFechaFinEstimada() { return fechaFinEstimada; }
    public void setFechaFinEstimada(String fechaFinEstimada) { this.fechaFinEstimada = fechaFinEstimada; }

    public String getFechaFinReal() { return fechaFinReal; }
    public void setFechaFinReal(String fechaFinReal) { this.fechaFinReal = fechaFinReal; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getPrioridad() { return prioridad; }
    public void setPrioridad(String prioridad) { this.prioridad = prioridad; }

    public String getResponsable() { return responsable; }
    public void setResponsable(String responsable) { this.responsable = responsable; }

    public double getCostoEstimado() { return costoEstimado; }
    public void setCostoEstimado(double costoEstimado) { this.costoEstimado = costoEstimado; }

    public double getCostoReal() { return costoReal; }
    public void setCostoReal(double costoReal) { this.costoReal = costoReal; }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    public String getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(String fechaRegistro) { this.fechaRegistro = fechaRegistro; }
}
