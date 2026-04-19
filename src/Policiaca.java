public class Policiaca extends Libro {
    private String trama;
    private String personaje;

    public Policiaca(String autor, int numeroPaginas, String ISBN, String trama, String personaje) {
        super(autor, numeroPaginas, ISBN);
        this.trama = trama;
        this.personaje = personaje;
    }

    @Override
    public String toString() {
        return super.toString() + ", Género: Policiaca, Trama: " + trama + ", Personaje: " + personaje;
    }
}
