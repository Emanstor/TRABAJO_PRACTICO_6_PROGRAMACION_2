package tp6;

public class MainBiblioteca {
    public static void main(String[] args) {
        Biblioteca bib = new Biblioteca("Biblioteca Central");

        Autor a1 = new Autor("A001","Gabriel García Márquez","Colombia");
        Autor a2 = new Autor("A002","Julio Cortázar","Argentina"");
        Autor a3 = new Autor("A003","Isabel Allende","Chile");

        bib.agregarLibro("ISBN001","Cien Años de Soledad",1967,a1);
        bib.agregarLibro("ISBN002","Rayuela",1963,a2);
        bib.agregarLibro("ISBN003","La Casa de los Espíritus",1982,a3);
        bib.agregarLibro("ISBN004","El Coronel No Tiene Quien Le Escriba",1961,a1);
        bib.agregarLibro("ISBN005","Bestiario",1951,a2);

        System.out.println("--- Listar libros ---");
        bib.listarLibros();

        System.out.println("\n--- Buscar por ISBN ISBN003 ---");
        System.out.println(bib.buscarLibroPorIsbn("ISBN003"));

        System.out.println("\n--- Filtrar por año 1963 ---");
        bib.filtrarLibrosPorAnio(1963).forEach(System.out::println);

        System.out.println("\n--- Eliminar ISBN004 ---");
        bib.eliminarLibro("ISBN004");
        bib.listarLibros();

        System.out.println("\n--- Cantidad total de libros ---");
        System.out.println(bib.obtenerCantidadLibros());

        System.out.println("\n--- Autores disponibles ---");
        bib.mostrarAutoresDisponibles();
    }
}
