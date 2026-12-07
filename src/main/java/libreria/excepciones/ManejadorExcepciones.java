package libreria.excepciones;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import java.util.Map;

@ControllerAdvice
public class ManejadorExcepciones {
    @ExceptionHandler({ExcepcionStock.class, ExcepcionProductoInactivo.class, ExcepcionVentaNoEncontrada.class, RuntimeException.class})
    public ResponseEntity<?> manejar(RuntimeException ex) {
        return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
    }
}