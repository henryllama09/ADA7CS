package libreria.dominio;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity @Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Venta {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime fecha;
    private BigDecimal total;
    @Enumerated(EnumType.STRING)
    private EstadoVenta estado;
    
    @ManyToOne @JoinColumn(name = "cliente_id") private Cliente cliente;
    @ManyToOne @JoinColumn(name = "usuario_id") private Usuario usuario;
    @OneToMany(mappedBy = "venta", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetalleVenta> detalles;

    public void cancelar() {
        if (this.estado == EstadoVenta.CANCELADA) {
            throw new RuntimeException("La venta ya está cancelada");
        }
        this.estado = EstadoVenta.CANCELADA;
    }
}