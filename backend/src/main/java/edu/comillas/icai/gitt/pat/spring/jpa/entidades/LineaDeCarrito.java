package edu.comillas.icai.gitt.pat.spring.jpa.entidades;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class LineaDeCarrito {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idLinea;

    @ManyToOne(optional = false)
    @JoinColumn(name = "carrito_id", nullable = false)
    @JsonProperty("carrito")
    private Carrito carrito;

    @Column(nullable = false)
    private Long idArticulo;

    @Column(nullable = false)
    private float precioUnitario;

    @Column(nullable = false)
    private Integer numeroUnidades;

    @Column(nullable = false)
    private float costeLinea;

    public LineaDeCarrito() {}
    public LineaDeCarrito(Carrito carrito, Long id, float precioUnitario, Integer numeroUnidades, float costeLinea) {}

}