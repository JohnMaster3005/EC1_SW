package pe.idat.biblioteca.service;

import org.springframework.stereotype.Service;
import pe.idat.biblioteca.entity.Libro;
import pe.idat.biblioteca.exception.LibroNotFoundException;
import pe.idat.biblioteca.repository.LibroRepository;

import java.util.List;

@Service
public class LibroService {

    private final LibroRepository libroRepository;

    // Inyección por constructor (correcto para el examen)
    public LibroService(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    // LISTAR TODOS
    public List<Libro> listarTodos() {
        return libroRepository.findAll();
    }

    // OBTENER POR ID
    public Libro obtenerPorId(Long id) {
        return libroRepository.findById(id)
                .orElseThrow(() ->
                        new LibroNotFoundException("Libro no encontrado con id: " + id)
                );
    }

    // GUARDAR
    public Libro guardar(Libro libro) {
        return libroRepository.save(libro);
    }

    // ACTUALIZAR
    public Libro actualizar(Long id, Libro libro) {

        Libro existente = obtenerPorId(id);

        existente.setTitulo(libro.getTitulo());
        existente.setAutor(libro.getAutor());
        existente.setIsbn(libro.getIsbn());
        existente.setAnioPublicacion(libro.getAnioPublicacion());
        existente.setStock(libro.getStock());
        existente.setPrecio(libro.getPrecio());

        return libroRepository.save(existente);
    }

    // ELIMINAR
    public void eliminar(Long id) {
        Libro libro = obtenerPorId(id);
        libroRepository.delete(libro);
    }
}
