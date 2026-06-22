package pe.cibertec.farmacia.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class VentaDTO {

    private Integer nroVenta;
    private String clienteNombre;
    private String clienteDni;
    private LocalDate fechaVenta;
    private String tipoComprobante;
    private BigDecimal total;
    private String estado;

    public VentaDTO() {}

    public VentaDTO(Integer nroVenta, String clienteNombre, String clienteDni,
                    LocalDate fechaVenta, String tipoComprobante, BigDecimal total, String estado) {
        this.nroVenta = nroVenta;
        this.clienteNombre = clienteNombre;
        this.clienteDni = clienteDni;
        this.fechaVenta = fechaVenta;
        this.tipoComprobante = tipoComprobante;
        this.total = total;
        this.estado = estado;
    }

    public Integer getNroVenta()          { return nroVenta; }
    public String getClienteNombre()      { return clienteNombre; }
    public String getClienteDni()         { return clienteDni; }
    public LocalDate getFechaVenta()      { return fechaVenta; }
    public String getTipoComprobante()    { return tipoComprobante; }
    public BigDecimal getTotal()          { return total; }
    public String getEstado()             { return estado; }

    public void setNroVenta(Integer nroVenta)             { this.nroVenta = nroVenta; }
    public void setClienteNombre(String clienteNombre)    { this.clienteNombre = clienteNombre; }
    public void setClienteDni(String clienteDni)          { this.clienteDni = clienteDni; }
    public void setFechaVenta(LocalDate fechaVenta)       { this.fechaVenta = fechaVenta; }
    public void setTipoComprobante(String tipoComprobante){ this.tipoComprobante = tipoComprobante; }
    public void setTotal(BigDecimal total)                { this.total = total; }
    public void setEstado(String estado)                  { this.estado = estado; }
}
