package edu.comillas.icai.gitt.pat.spring.jpa.entidades;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Data
public class Operacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Tipo tipo;

    @ManyToOne
    @JoinColumn
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Carrito carrito;

    @ManyToOne
    @JoinColumn
    @OnDelete(action = OnDeleteAction.CASCADE)
    private LineaDeCarrito lineaDeCarrito;

    @ManyToOne
    @JoinColumn
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Usuario usuario;

    public Operacion(Tipo tipo, Carrito carrito, Usuario usuario) {
        this.tipo = tipo;
        this.carrito = carrito;
        this.usuario = usuario;
    }

    public Operacion(Tipo tipo, LineaDeCarrito lineaDeCarrito, Usuario usuario) {
        this.tipo = tipo;
        this.lineaDeCarrito = lineaDeCarrito;
        this.usuario = usuario;
    }

    Operacion() {}
}