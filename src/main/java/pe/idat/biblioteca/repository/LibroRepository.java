package pe.idat.biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.idat.biblioteca.entity.Libro;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {
}
