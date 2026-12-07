package libreria.repositorio;
import libreria.dominio.MovimientoInventario;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RepositorioMovimiento extends JpaRepository<MovimientoInventario, Long> {}