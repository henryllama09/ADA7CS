package libreria;

import libreria.dominio.*;
import libreria.repositorio.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.math.BigDecimal;

@SpringBootApplication
public class InicioAplicacion {
    public static void main(String[] args) {
        SpringApplication.run(InicioAplicacion.class, args);
    }

    @Bean
    public CommandLineRunner datosIniciales(RepositorioUsuario repoU, RepositorioCategoria repoC, RepositorioProducto repoP, RepositorioCliente repoCli, PasswordEncoder encoder) {
        return args -> {
            if (repoU.count() == 0) {
                repoU.save(Usuario.builder().username("admin").password(encoder.encode("admin123")).rol(Rol.ADMINISTRADOR).activo(true).build());
                repoU.save(Usuario.builder().username("cajero").password(encoder.encode("cajero123")).rol(Rol.CAJERO).activo(true).build());
                
                Categoria libros = repoC.save(Categoria.builder().nombre("Libros").build());
                repoP.save(Producto.builder().nombre("Cien Años de Soledad").precio(new BigDecimal("250.00")).stock(10).activo(true).categoria(libros).build());
                repoP.save(Producto.builder().nombre("Calculadora Científica").precio(new BigDecimal("180.00")).stock(5).activo(true).categoria(libros).build());
                
                repoCli.save(Cliente.builder().nombre("Cliente General").identificacion("000").email("general@test.com").build());
            }
        };
    }
}