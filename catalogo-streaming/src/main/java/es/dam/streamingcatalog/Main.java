package es.dam.streamingcatalog;

import java.time.LocalDate;
import java.util.List;

import es.dam.streamingcatalog.model.Critica;
import es.dam.streamingcatalog.model.Estudio;
import es.dam.streamingcatalog.model.Pelicula;
import es.dam.streamingcatalog.repository.CriticaRepository;
import es.dam.streamingcatalog.repository.EstudioRepository;
import es.dam.streamingcatalog.repository.PeliculaRepository;

public class Main {
    public static void main(String[] args) {
        EstudioRepository estudioRepo = new EstudioRepository();
        PeliculaRepository peliculaRepo = new PeliculaRepository();
        CriticaRepository criticaRepo = new CriticaRepository();

        Estudio estudio = new Estudio("Warner Bros", LocalDate.of(1923, 4, 4));
        estudioRepo.save(estudio);
        System.out.println("Estudio creado: " + estudio);

        // Peliculas nuevas
        Pelicula pelicula1 = new Pelicula("El Señor de los Anillos: La Comunidad del Anillo", 2001, "Fantasía épica");
        estudio.addPelicula(pelicula1);
        peliculaRepo.save(pelicula1);

        Pelicula pelicula2 = new Pelicula("Interstellar", 2014, "Ciencia ficción");
        estudio.addPelicula(pelicula2);
        peliculaRepo.save(pelicula2);

        Pelicula pelicula3 = new Pelicula("Gladiator", 2000, "Acción/Drama histórico");
        estudio.addPelicula(pelicula3);
        peliculaRepo.save(pelicula3);

        Pelicula pelicula4 = new Pelicula("Joker", 2019, "Drama psicológico");
        estudio.addPelicula(pelicula4);
        peliculaRepo.save(pelicula4);

        System.out.println("Películas creadas: " + pelicula1 + ", " + pelicula2 + ", " + pelicula3 + " y " + pelicula4);

        // Criticas
        Critica critica1 = new Critica("Ana", 10, "Una obra maestra de la fantasía moderna");
        pelicula1.addCritica(critica1);
        criticaRepo.save(critica1);

        Critica critica2 = new Critica("Miguel", 9, "Interstellar mezcla ciencia y emoción de forma brillante");
        pelicula2.addCritica(critica2);
        criticaRepo.save(critica2);

        Critica critica3 = new Critica("Sofía", 8, "Gladiator es épica y emocionante, con un gran Russell Crowe");
        pelicula3.addCritica(critica3);
        criticaRepo.save(critica3);

        Critica critica4 = new Critica("David", 9,
                "Joker es intensa y perturbadora, una actuación inolvidable de Joaquin Phoenix");
        pelicula4.addCritica(critica4);
        criticaRepo.save(critica4);

        System.out.println("Críticas añadidas: ");
        System.out.println(" - " + pelicula1.getTitulo() + ": " + pelicula1.getCriticas().size());
        System.out.println(" - " + pelicula2.getTitulo() + ": " + pelicula2.getCriticas().size());
        System.out.println(" - " + pelicula3.getTitulo() + ": " + pelicula3.getCriticas().size());
        System.out.println(" - " + pelicula4.getTitulo() + ": " + pelicula4.getCriticas().size());

        // Actualizacion
        pelicula3.setAnioLanzamiento(2001);
        peliculaRepo.update(pelicula3);
        System.out.println("Película actualizada: " + pelicula3);

        // Consulta posterior 2005
        List<Pelicula> posteriores = peliculaRepo.findByAnioMayorQue(2005);
        System.out.println("Películas posteriores al año 2005:");
        for (Pelicula p : posteriores) {
            System.out.println(p);
        }

        estudio.getPeliculas().size();

        estudioRepo.delete(estudio);
        System.out.println("Estudio eliminado. Películas restantes: " + peliculaRepo.findAll().size());
        System.out.println("Críticas restantes: " + criticaRepo.findAll().size());
    }
}
