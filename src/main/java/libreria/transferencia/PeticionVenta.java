package libreria.transferencia;
import lombok.Data;
import java.util.List;

@Data
public class PeticionVenta {
    private Long clienteId;
    private List<DetallePeticion> detalles;

    @Data
    public static class DetallePeticion {
        private Long productoId;
        private Integer cantidad;
    }
}