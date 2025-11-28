package tp6;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private String nombre;
    private List<Libro> libros = new ArrayList<>();

    public Biblioteca(String nombre) {
        this.nombre = nombre;
    }

    public void agregarLibro(String isbn, String titulo, int anioPublicacion, Autor autor) {
        Libro l = new Libro(isbn, titulo, anioPublicacion, autor);
        libros.add(l);
    }

    public void listarLibros() {
        if (libros.isEmpty()) {
            System.out.println("No hay libros."); return;
        }
        for (Libro l : libros) l.mostrarInfo();
    }

    public Libro buscarLibroPorIsbn(String isbn) {
        for (Libro l : libros) if (l.getIsbn().equals(isbn)) return l;
        return null;
    }

    public boolean eliminarLibro(String isbn) {
        Libro l = buscarLibroPorIsbn(isbn);
        if (l != null) { libros.remove(l); return true; }
        return false;
    }

    public int obtenerCantidadLibros() { return libros.size(); }

    public List<Libro> filtrarLibrosPorAnio(int anio) {
        List<Libro> salida = new ArrayList<>();
        for (Libro l : libros) if (l.getAnioPublicacion() == anio) salida.add(l);
        return salida;
    }

    public void mostrarAutoresDisponibles() {
        List<Autor> autores = new ArrayList<>();
        for (Libro l : libros) {
            if (!autores.contains(l.getAutor())) autores.add(l.getAutor());
        }
        for (Autor a : autores) a.mostrarInfo();
    }
}
