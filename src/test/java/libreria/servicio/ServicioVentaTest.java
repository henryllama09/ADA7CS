package libreria.servicio;

import libreria.dominio.*;
import libreria.transferencia.PeticionVenta;
import libreria.excepciones.ExcepcionStock;
import libreria.repositorio.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ServicioVentaTest {

    @Mock private RepositorioVenta repoVenta;
    @Mock private RepositorioProducto repoProducto;
    @Mock private RepositorioMovimiento repoMovimiento;
    @Mock private RepositorioCliente repoCliente;
    @Mock private RepositorioUsuario repoUsuario;

    @InjectMocks private ServicioVenta servicioVenta;

    private Cliente cliente;
    private Usuario usuario;
    private Producto producto;

    @BeforeEach
    void setUp() {
        cliente = Cliente.builder().id(1L).nombre("Test").build();
        usuario = Usuario.builder().id(1L).username("cajero").build();
        producto = Producto.builder().id(1L).nombre("Libro").precio(BigDecimal.TEN).stock(5).activo(true).build();
    }

    @Test
    void registrarVenta_exitoso() {
        when(repoCliente.findById(1L)).thenReturn(Optional.of(cliente));
        when(repoUsuario.findByUsername("cajero")).thenReturn(Optional.of(usuario));
        when(repoProducto.findById(1L)).thenReturn(Optional.of(producto));
        when(repoVenta.save(any(Venta.class))).thenAnswer(i -> i.getArgument(0));

        PeticionVenta peticion = new PeticionVenta();
        peticion.setClienteId(1L);
        PeticionVenta.DetallePeticion det = new PeticionVenta.DetallePeticion();
        det.setProductoId(1L);
        det.setCantidad(2);
        peticion.setDetalles(List.of(det));

        Venta venta = servicioVenta.registrarVenta(peticion, "cajero");

        assertNotNull(venta);
        assertEquals(new BigDecimal("20"), venta.getTotal());
        assertEquals(3, producto.getStock());
        verify(repoMovimiento, times(1)).save(any());
    }

    @Test
    void registrarVenta_stockInsuficiente() {
        producto.setStock(1);
        when(repoCliente.findById(1L)).thenReturn(Optional.of(cliente));
        when(repoUsuario.findByUsername("cajero")).thenReturn(Optional.of(usuario));
        when(repoProducto.findById(1L)).thenReturn(Optional.of(producto));

        PeticionVenta peticion = new PeticionVenta();
        peticion.setClienteId(1L);
        PeticionVenta.DetallePeticion det = new PeticionVenta.DetallePeticion();
        det.setProductoId(1L);
        det.setCantidad(2);
        peticion.setDetalles(List.of(det));

        assertThrows(ExcepcionStock.class, () -> servicioVenta.registrarVenta(peticion, "cajero"));
        verify(repoVenta, never()).save(any());
    }
}