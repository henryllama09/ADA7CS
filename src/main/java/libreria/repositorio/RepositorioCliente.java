package libreria.repositorio;
import libreria.dominio.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RepositorioCliente extends JpaRepository<Cliente, Long> {}