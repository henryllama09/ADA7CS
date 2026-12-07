package libreria.dominio;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity @Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Producto {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String nombre;
    @Column(nullable = false)
    private BigDecimal precio;
    @Column(nullable = false)
    private Integer stock;
    private boolean activo;
    
    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    public void descontarStock(int cantidad) {
        if (this.stock < cantidad) {
            throw new RuntimeException("Stock insuficiente");
        }
        this.stock -= cantidad;
    }
    public void aumentarStock(int cantidad) {
        this.stock += cantidad;
    }
}