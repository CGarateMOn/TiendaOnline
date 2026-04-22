package edu.comillas.icai.gitt.pat.spring.jpa.repositorios;

import edu.comillas.icai.gitt.pat.spring.jpa.entidades.Usuario;
import org.springframework.data.repository.CrudRepository;
import org.springframework.web.bind.annotation.RequestParam;

public interface RepoUsuarios extends CrudRepository<Usuario, Long> {
    public Usuario findByCredenciales(@RequestParam String credenciales);
}
