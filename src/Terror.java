public class Terror extends Libro {
    private String calificacion;

    public Terror(String autor, int numeroPaginas, String ISBN, String calificacion) {
        super(autor, numeroPaginas, ISBN);
        this.calificacion = calificacion;
    }

    @Override
    public String toString() {
        return super.toString() + ", Género: Terror, Calificación: " + calificacion;
    }
}