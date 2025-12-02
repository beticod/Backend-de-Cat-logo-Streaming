package es.dam.streamingcatalog.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;

@Entity
@Table(name = "estudios")
public class Estudio {
    // columnas
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    private LocalDate fundacion;

    @OneToMany(mappedBy = "estudio", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Pelicula> peliculas = new ArrayList<>();

    // constructores
    public Estudio() {
    }

    public Estudio(String nombre, LocalDate fundacion) {
        this.nombre = nombre;
        this.fundacion = fundacion;
    }

    public void addPelicula(Pelicula p) {
        peliculas.add(p);
        p.setEstudio(this);
    }

    public void removePelicula(Pelicula p) {
        peliculas.remove(p);
        p.setEstudio(null);
    }

    // get and set
    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFundacion() {
        return fundacion;
    }

    public void setFundacion(LocalDate fundacion) {
        this.fundacion = fundacion;
    }

    public List<Pelicula> getPeliculas() {
        return peliculas;
    }

    @Override
    public String toString() {
        return "Estudio{id=" + id + ", nombre='" + nombre + "'}";
    }
}
