package libreria.controlador;
import libreria.dominio.*;
import libreria.servicio.ServicioReporte;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reportes")
@RequiredArgsConstructor
public class ControladorReporte {
    private final ServicioReporte servicioReporte;

    @GetMapping("/ventas")
    public List<Venta> ventas(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
        return servicioReporte.ventasPorFecha(fecha);
    }
    @GetMapping("/inventario")
    public List<Producto> inventario() { return servicioReporte.reporteInventario(); }
}