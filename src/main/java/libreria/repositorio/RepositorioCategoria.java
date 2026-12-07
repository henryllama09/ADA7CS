package libreria.repositorio;
import libreria.dominio.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RepositorioCategoria extends JpaRepository<Categoria, Long> {}