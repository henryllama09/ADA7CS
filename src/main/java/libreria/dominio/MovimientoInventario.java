package libreria.dominio;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity @Data @NoArgsConstructor @AllArgsConstructor @Builder
public class MovimientoInventario {
    public static final String MOTIVO_VENTA = "Venta";
    public static final String MOTIVO_CANCELACION = "Cancelación de Venta";
    public static final String TIPO_SALIDA = "SALIDA";
    public static final String TIPO_ENTRADA = "ENTRADA";

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne @JoinColumn(name = "producto_id") private Producto producto;
    private Integer cantidad;
    private String tipo;
    private String motivo;
    private LocalDateTime fecha;
}