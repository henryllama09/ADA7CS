package libreria.servicio;
import libreria.dominio.*;
import libreria.repositorio.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.*;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ServicioReporte {
    private final RepositorioVenta repoVenta;
    private final RepositorioProducto repoProducto;

    public List<Venta> ventasPorFecha(LocalDate fecha) {
        return repoVenta.findByFechaBetween(fecha.atStartOfDay(), fecha.atTime(LocalTime.MAX));
    }
    public List<Producto> reporteInventario() { return repoProducto.findAll(); }
}