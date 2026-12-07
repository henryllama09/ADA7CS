package libreria.repositorio;
import libreria.dominio.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RepositorioProducto extends JpaRepository<Producto, Long> {}