package edu.comillas.icai.gitt.pat.spring.jpa.repositorios;

import edu.comillas.icai.gitt.pat.spring.jpa.entidades.Operacion;
import org.springframework.data.repository.CrudRepository;

public interface RepoOperacion extends CrudRepository<Operacion, Long> {
}
