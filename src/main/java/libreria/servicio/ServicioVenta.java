package libreria.servicio;

import libreria.dominio.*;
import libreria.transferencia.PeticionVenta;
import libreria.excepciones.*;
import libreria.repositorio.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class ServicioVenta {
    private final RepositorioVenta repoVenta;
    private final RepositorioProducto repoProducto;
    private final RepositorioMovimiento repoMovimiento;
    private final RepositorioCliente repoCliente;
    private final RepositorioUsuario repoUsuario;

    @Transactional
    public Venta registrarVenta(PeticionVenta peticion, String username) {
        Cliente cliente = repoCliente.findById(peticion.getClienteId()).orElseThrow(() -> new RuntimeException("Cliente no existe"));
        Usuario usuario = repoUsuario.findByUsername(username).orElseThrow(() -> new RuntimeException("Usuario no existe"));

        Venta venta = Venta.builder()
            .fecha(LocalDateTime.now()).estado(EstadoVenta.ACTIVA)
            .cliente(cliente).usuario(usuario).detalles(new ArrayList<>()).total(BigDecimal.ZERO).build();

        BigDecimal total = BigDecimal.ZERO;

        for (PeticionVenta.DetallePeticion req : peticion.getDetalles()) {
            Producto producto = repoProducto.findById(req.getProductoId()).orElseThrow(() -> new RuntimeException("Producto no existe"));
            
            if (!producto.isActivo()) throw new ExcepcionProductoInactivo("Producto inactivo: " + producto.getNombre());
            if (producto.getStock() < req.getCantidad()) throw new ExcepcionStock("Stock insuficiente para: " + producto.getNombre());

            producto.descontarStock(req.getCantidad());
            repoProducto.save(producto);

            MovimientoInventario mov = MovimientoInventario.builder()
                .producto(producto).cantidad(req.getCantidad()).tipo(MovimientoInventario.TIPO_SALIDA)
                .motivo(MovimientoInventario.MOTIVO_VENTA).fecha(LocalDateTime.now()).build();
            repoMovimiento.save(mov);

            BigDecimal subtotal = producto.getPrecio().multiply(BigDecimal.valueOf(req.getCantidad()));
            total = total.add(subtotal);

            venta.getDetalles().add(DetalleVenta.builder().venta(venta).producto(producto).cantidad(req.getCantidad()).subtotal(subtotal).build());
        }
        venta.setTotal(total);
        return repoVenta.save(venta);
    }

    @Transactional
    public Venta cancelarVenta(Long ventaId) {
        Venta venta = repoVenta.findById(ventaId).orElseThrow(() -> new ExcepcionVentaNoEncontrada("Venta no encontrada"));
        venta.cancelar();

        for (DetalleVenta det : venta.getDetalles()) {
            Producto producto = det.getProducto();
            producto.aumentarStock(det.getCantidad());
            repoProducto.save(producto);

            MovimientoInventario mov = MovimientoInventario.builder()
                .producto(producto).cantidad(det.getCantidad()).tipo(MovimientoInventario.TIPO_ENTRADA)
                .motivo(MovimientoInventario.MOTIVO_CANCELACION).fecha(LocalDateTime.now()).build();
            repoMovimiento.save(mov);
        }
        return repoVenta.save(venta);
    }
}