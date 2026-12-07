package libreria.repositorio;
import libreria.dominio.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface RepositorioUsuario extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByUsername(String username);
}