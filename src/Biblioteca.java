import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private String nombre;
    private String director;
    private Catalogo catalogo;

    public Biblioteca(String nombre, String director) {
        this.nombre = nombre;
        this.director = director;
    }

    // Construir catálogo
    public void construirCatalogo(int capacidadMax) {
        this.catalogo = new Catalogo(capacidadMax);
        System.out.println("Catálogo creado con capacidad para " + capacidadMax + " libros.");
    }

    // Manejo de la excepción de RunTime si el catálogo no existe
    public Catalogo getCatalogo() {
        if (this.catalogo == null) {
            throw new RuntimeException("Error de RunTime: El catálogo no existe en esta biblioteca.");
        }
        return this.catalogo;
    }

    // --- CLASE ANIDADA  ---
    public class Catalogo {
        private Libro[] libros;
        private int cantidadActual;

        public Catalogo(int capacidadMax) {
            this.libros = new Libro[capacidadMax];
            this.cantidadActual = 0;
        }

        // Agregar libros
        public void agregarLibro(Libro libro) throws CatalogoLlenoException {
            if (cantidadActual >= libros.length) {
                // Excepción personalizada si no hay hueco
                throw new CatalogoLlenoException("No hay hueco en el catálogo para meter libros.");
            }
            libros[cantidadActual] = libro;
            cantidadActual++;
            System.out.println("Libro añadido: " + libro.getISBN());
        }

        // Buscar libro por ISBN
        public Libro buscarLibro(String isbn) throws LibroNoEncontradoException {
            for (int i = 0; i < cantidadActual; i++) {
                if (libros[i].getISBN().equals(isbn)) {
                    return libros[i];
                }
            }
            // Excepción personalizada si no se encuentra
            throw new LibroNoEncontradoException("No hay libro en la búsqueda con ISBN: " + isbn);
        }

        // Muestra todos los libros
        public void mostrarLibros() {
            System.out.println("--- Catálogo de la Biblioteca ---");
            for (int i = 0; i < cantidadActual; i++) {
                System.out.println(libros[i].toString());
            }
        }


        public List<Libro> obtenerListaLibros() {
            List<Libro> lista = new ArrayList<>();
            for (int i = 0; i < cantidadActual; i++) {
                lista.add(libros[i]);
            }
            return lista;
        }
    }
}