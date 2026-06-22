package pe.cibertec.farmacia.dto;

import java.math.BigDecimal;

public class ProductoDTO {

    private Integer idProducto;
    private String nombreProducto;
    private BigDecimal precioUnitario;
    private Integer stock;
    private String unidadMedida;
    private String categoriaNombre;
    private String laboratorio;

    public ProductoDTO() {}

    public ProductoDTO(Integer idProducto, String nombreProducto, BigDecimal precioUnitario,
                       Integer stock, String unidadMedida, String categoriaNombre, String laboratorio) {
        this.idProducto      = idProducto;
        this.nombreProducto  = nombreProducto;
        this.precioUnitario  = precioUnitario;
        this.stock           = stock;
        this.unidadMedida    = unidadMedida;
        this.categoriaNombre = categoriaNombre;
        this.laboratorio     = laboratorio;
    }

    public Integer getIdProducto()          { return idProducto; }
    public String  getNombreProducto()      { return nombreProducto; }
    public BigDecimal getPrecioUnitario()   { return precioUnitario; }
    public Integer getStock()               { return stock; }
    public String  getUnidadMedida()        { return unidadMedida; }
    public String  getCategoriaNombre()     { return categoriaNombre; }
    public String  getLaboratorio()         { return laboratorio; }

    public void setIdProducto(Integer idProducto)           { this.idProducto = idProducto; }
    public void setNombreProducto(String nombreProducto)    { this.nombreProducto = nombreProducto; }
    public void setPrecioUnitario(BigDecimal precioUnitario){ this.precioUnitario = precioUnitario; }
    public void setStock(Integer stock)                     { this.stock = stock; }
    public void setUnidadMedida(String unidadMedida)        { this.unidadMedida = unidadMedida; }
    public void setCategoriaNombre(String categoriaNombre)  { this.categoriaNombre = categoriaNombre; }
    public void setLaboratorio(String laboratorio)          { this.laboratorio = laboratorio; }
}
