package pe.cibertec.farmacia.controlador;

import jakarta.servlet.http.HttpServletResponse;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import pe.cibertec.farmacia.dto.ProductoDTO;
import pe.cibertec.farmacia.dto.VentaDTO;
import pe.cibertec.farmacia.entidad.Producto;
import pe.cibertec.farmacia.entidad.Venta;
import pe.cibertec.farmacia.servicio.ProductoServicio;
import pe.cibertec.farmacia.servicio.VentaServicio;

import java.io.File;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/reporte")
public class ReporteControlador {

    @Autowired
    private ProductoServicio productoServicio;

    @Autowired
    private VentaServicio ventaServicio;

    @GetMapping("/menu")
    public String menuReportes(Model model) {
        model.addAttribute("titulo", "Modulo de Reportes");
        return "reporte/MenuReporte";
    }

    @GetMapping("/productos/pdf")
    public void reporteProductosPdf(HttpServletResponse response) throws Exception {

        List<Producto> entidades = productoServicio.listarTodos();

        List<ProductoDTO> dtos = entidades.stream().map(p -> new ProductoDTO(
                p.getIdProducto(),
                p.getNombreProducto(),
                p.getPrecioUnitario(),
                p.getStock(),
                p.getUnidadMedida()    != null ? p.getUnidadMedida()    : "-",
                p.getCategoria()       != null ? p.getCategoria().getNombreCategoria() : "-",
                p.getLaboratorio()     != null ? p.getLaboratorio()     : "-"
        )).collect(Collectors.toList());

        File plantilla = ResourceUtils.getFile("classpath:reports/rpt_productos.jrxml");
        JasperReport jasperReport = JasperCompileManager.compileReport(plantilla.getAbsolutePath());

        JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(dtos);

        Map<String, Object> parametros = new HashMap<>();
        parametros.put("titulo_reporte", "Listado de Productos - Farmacia SaludPlus S.A.C.");

        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parametros, dataSource);

        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "inline; filename=reporte_productos.pdf");

        OutputStream out = response.getOutputStream();
        JasperExportManager.exportReportToPdfStream(jasperPrint, out);
        out.flush();
        out.close();
    }

    @GetMapping("/ventas/pdf")
    public void reporteVentasPdf(HttpServletResponse response) throws Exception {

        List<Venta> entidades = ventaServicio.listarTodas();

        List<VentaDTO> dtos = entidades.stream().map(v -> new VentaDTO(
                v.getNroVenta(),
                v.getCliente().getNombreCompleto(),
                v.getCliente().getDni(),
                v.getFechaVenta(),
                v.getTipoComprobante(),
                v.getTotal(),
                v.getEstado()
        )).collect(Collectors.toList());

        File plantilla = ResourceUtils.getFile("classpath:reports/rpt_ventas.jrxml");
        JasperReport jasperReport = JasperCompileManager.compileReport(plantilla.getAbsolutePath());

        JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(dtos);

        Map<String, Object> parametros = new HashMap<>();
        parametros.put("titulo_reporte", "Reporte de Ventas - Farmacia SaludPlus S.A.C.");

        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parametros, dataSource);

        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "inline; filename=reporte_ventas.pdf");

        OutputStream out = response.getOutputStream();
        JasperExportManager.exportReportToPdfStream(jasperPrint, out);
        out.flush();
        out.close();
    }
}
