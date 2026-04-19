import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Crea biblioteca
        Biblioteca miBiblioteca = new Biblioteca("Universidad Europea", "Victoria Torres");

        try {
            // crea catalogo de 4 librosSS
            miBiblioteca.construirCatalogo(4);
            Biblioteca.Catalogo miCatalogo = miBiblioteca.getCatalogo();

            // agrega 5 libros al catálogo
            try {
                // añado libros usando la herencia
                miCatalogo.agregarLibro(new Terror("Stephen King", 450, "ISBN-111", "+18"));
                miCatalogo.agregarLibro(new Comedia("Cervantes", 200, "ISBN-222", "Satírico"));
                miCatalogo.agregarLibro(new Policiaca("Agatha Christie", 300, "ISBN-333", "Misterio", "Poirot"));
                miCatalogo.agregarLibro(new Terror("H.P. Lovecraft", 150, "ISBN-444", "+16"));

                // este 5 libro hara saltar la excepción personalizada
                System.out.println("\nIntentando añadir un quinto libro...");
                miCatalogo.agregarLibro(new Comedia("Autor Extra", 100, "ISBN-555", "Absurdo"));

            } catch (CatalogoLlenoException e) {
                System.err.println("Capturada excepción: " + e.getMessage());
            }

            System.out.println();

            // prueba de busqueda para activar la otra excepción personalizada
            try {
                System.out.println("Buscando un libro que no existe...");
                miCatalogo.buscarLibro("ISBN-999");
            } catch (LibroNoEncontradoException e) {
                System.err.println("Capturada excepción de búsqueda: " + e.getMessage());
            }

            System.out.println();

            // muestra la información de todos los libros
            miCatalogo.mostrarLibros();

            // exporta todos los libros del catálogo a un fichero libros.obj
            exportarDatos(miCatalogo.obtenerListaLibros());

        } catch (RuntimeException e) {
            // manejo de excepción de RunTime si el catálogo no existe
            System.err.println("Error de sistema: " + e.getMessage());
        }
    }


    private static void exportarDatos(List<Libro> lista) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("libros.obj"))) {
            oos.writeObject(lista);
            System.out.println("\n[ÉXITO] El catálogo ha sido exportado a 'libros.obj' correctamente.");
        } catch (IOException e) {
            System.err.println("Error al exportar el fichero: " + e.getMessage());
        }
    }
}