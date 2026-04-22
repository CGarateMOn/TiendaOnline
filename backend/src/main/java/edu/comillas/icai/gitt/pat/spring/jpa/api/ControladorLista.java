package edu.comillas.icai.gitt.pat.spring.jpa.api;

import edu.comillas.icai.gitt.pat.spring.jpa.entidades.Carrito;
import edu.comillas.icai.gitt.pat.spring.jpa.entidades.LineaDeCarrito;
import edu.comillas.icai.gitt.pat.spring.jpa.entidades.Usuario;
import edu.comillas.icai.gitt.pat.spring.jpa.servicios.ServicioBasico;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = {"*", "null"})
public class ControladorLista {
    @Autowired
    ServicioBasico servicioBasico;

    @PostMapping("/api/Linea")
    @ResponseStatus(HttpStatus.CREATED)
    public LineaDeCarrito crearLinea(@RequestParam String credenciales,
                                     @RequestParam Long idCarrito,
                                     @RequestParam Long idArticulo,
                                     @RequestParam float precioUnitario,
                                     @RequestParam Integer numeroUnidades) {
        Usuario usuario = servicioBasico.autentica(credenciales);
        return servicioBasico.anadirLinea(idCarrito, idArticulo, precioUnitario, numeroUnidades, usuario);
    }

    @DeleteMapping("/api/Linea/Delete")
    public void borrarLinea(@RequestParam Long idLinea,
                            @RequestParam String credenciales) {
        Usuario usuario = servicioBasico.autentica(credenciales);
        servicioBasico.borrarLinea(idLinea, usuario);
    }

    @PostMapping("/api/Usuario")
    @ResponseStatus(HttpStatus.CREATED)
    public Usuario crearUsuario(@Valid @RequestBody Usuario usuario) {
        return servicioBasico.crearUsuario(usuario);
    }

    @GetMapping("/api/Carrito")
    public Carrito obtenerCarrito(@RequestParam String credenciales) {
        Usuario usuario = servicioBasico.autentica(credenciales);
        return servicioBasico.obtenerCarrito(usuario);
    }

    @GetMapping("/api/Linea")
    public List<LineaDeCarrito> obtenerLineas(@RequestParam String credenciales) {
        Usuario usuario = servicioBasico.autentica(credenciales);
        Carrito carrito = servicioBasico.obtenerCarrito(usuario);
        return servicioBasico.obtenerLineas(carrito);
    }
}