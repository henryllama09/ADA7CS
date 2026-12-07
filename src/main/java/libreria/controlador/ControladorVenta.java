package libreria.controlador;
import libreria.dominio.Venta;
import libreria.transferencia.PeticionVenta;
import libreria.servicio.ServicioVenta;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ventas")
@RequiredArgsConstructor
public class ControladorVenta {
    private final ServicioVenta servicioVenta;

    @PostMapping
    public ResponseEntity<Venta> registrar(@RequestBody PeticionVenta peticion, Authentication auth) {
        return ResponseEntity.ok(servicioVenta.registrarVenta(peticion, auth.getName()));
    }

    @PutMapping("/{id}/cancelar")
    public ResponseEntity<Venta> cancelar(@PathVariable Long id) {
        return ResponseEntity.ok(servicioVenta.cancelarVenta(id));
    }
}