package libreria.dominio;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity @Data @NoArgsConstructor @AllArgsConstructor @Builder
public class DetalleVenta {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne @JoinColumn(name = "venta_id") private Venta venta;
    @ManyToOne @JoinColumn(name = "producto_id") private Producto producto;
    private Integer cantidad;
    private BigDecimal subtotal;
}