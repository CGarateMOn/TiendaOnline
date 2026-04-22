package edu.comillas.icai.gitt.pat.spring.jpa.servicios;

import edu.comillas.icai.gitt.pat.spring.jpa.entidades.*;
import edu.comillas.icai.gitt.pat.spring.jpa.repositorios.RepoCarrito;
import edu.comillas.icai.gitt.pat.spring.jpa.repositorios.RepoLineaDeCarritos;
import edu.comillas.icai.gitt.pat.spring.jpa.repositorios.RepoOperacion;
import edu.comillas.icai.gitt.pat.spring.jpa.repositorios.RepoUsuarios;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ServicioBasico {
    @Autowired
    RepoUsuarios repoUsuarios;
    @Autowired
    RepoLineaDeCarritos repoLineaDeCarritos;
    @Autowired
    RepoCarrito repoCarrito;
    @Autowired
    RepoOperacion repoOperacion;

    public Usuario autentica(String credenciales) {
        Usuario usuario = repoUsuarios.findByCredenciales(credenciales);

        if (usuario == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales incorrectas");
        }
        return usuario;
    }

    @Transactional
    public LineaDeCarrito anadirLinea(Long idCarrito, Long idArticulo, float precioUnitario, Integer numeroUnidades, Usuario usuario) {
        Carrito carrito = repoCarrito.findById(idCarrito)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Carrito no encontrado"));

        LineaDeCarrito linea = new LineaDeCarrito();
        linea.setCarrito(carrito);
        linea.setIdArticulo(idArticulo);
        linea.setPrecioUnitario(precioUnitario);
        linea.setNumeroUnidades(numeroUnidades);
        linea.setCosteLinea(precioUnitario * numeroUnidades);

        repoLineaDeCarritos.save(linea);
        repoOperacion.save(new Operacion(Tipo.CREACION, linea, usuario));
        carrito.setPrecio(carrito.getPrecio() + linea.getCosteLinea());
        return linea;
    }

    @Transactional
    public void borrarLinea(long idLinea, Usuario usuario) {
        LineaDeCarrito linea = repoLineaDeCarritos.findById(idLinea)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND,
                                "Linea no encontrada"));
        Carrito carrito = linea.getCarrito();
        carrito.setPrecio( carrito.getPrecio() - linea.getCosteLinea());
        repoLineaDeCarritos.delete(linea);
    }

    @Transactional
    public Usuario crearUsuario(Usuario usuario) {
        if (repoUsuarios.findByCredenciales(usuario.getCredenciales()) != null)
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Credenciales ya en uso");
        repoUsuarios.save(usuario);
        Carrito carrito = new Carrito();
        carrito.setUsuario(usuario);
        carrito.setPrecio(0f);
        repoCarrito.save(carrito);
        return usuario;
    }

    public Carrito obtenerCarrito(Usuario usuario) {
        return repoCarrito.findByUsuario(usuario)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Carrito no encontrado"));
    }
    public List<LineaDeCarrito> obtenerLineas(Carrito carrito) {
        return repoLineaDeCarritos.findByCarrito(carrito);
    }

}
