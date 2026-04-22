package edu.comillas.icai.gitt.pat.spring.jpa.repositorios;

import edu.comillas.icai.gitt.pat.spring.jpa.entidades.Carrito;
import edu.comillas.icai.gitt.pat.spring.jpa.entidades.LineaDeCarrito;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface RepoLineaDeCarritos extends CrudRepository<LineaDeCarrito, Long> {
    List<LineaDeCarrito> findByCarrito(Carrito carrito);
}
