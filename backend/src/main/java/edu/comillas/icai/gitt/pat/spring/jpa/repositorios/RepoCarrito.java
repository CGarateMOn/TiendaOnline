package edu.comillas.icai.gitt.pat.spring.jpa.repositorios;

import edu.comillas.icai.gitt.pat.spring.jpa.entidades.Carrito;
import edu.comillas.icai.gitt.pat.spring.jpa.entidades.Usuario;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface RepoCarrito extends CrudRepository<Carrito, Long> {
    Optional<Carrito> findByUsuario(Usuario usuario);
}
