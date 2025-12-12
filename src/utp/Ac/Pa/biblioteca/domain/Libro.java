package utp.Ac.Pa.biblioteca.domain;

public class Libro {
    private int id;
    private String titulo;
    private String autor;
    private Categoria categoria;
    private Editorial editorial;
    private int anioPublicacion;
    private int totalEjemplares;
    private int ejemplaresDisponibles;
    private int contadorPrestamos;

    public Libro(int id, String titulo, String autor, Categoria categoria,
                 Editorial editorial, int anioPublicacion, int totalEjemplares) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
        this.editorial = editorial;
        this.anioPublicacion = anioPublicacion;
        this.totalEjemplares = totalEjemplares;
        this.ejemplaresDisponibles = totalEjemplares;
        this.contadorPrestamos = 0;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public Editorial getEditorial() {
        return editorial;
    }

    public int getEjemplaresDisponibles() {
        return ejemplaresDisponibles;
    }

    public int getContadorPrestamos() {
        return contadorPrestamos;
    }

    public boolean prestarEjemplar() {
        if (ejemplaresDisponibles > 0) {
            ejemplaresDisponibles--;
            contadorPrestamos++;
            return true;
        }
        return false;
    }

    public void devolverEjemplar() {
        if (ejemplaresDisponibles < totalEjemplares) {
            ejemplaresDisponibles++;
        }
    }

    @Override
    public String toString() {
        return "Libro{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", categoria=" + categoria +
                ", editorial=" + editorial +
                ", disponibles=" + ejemplaresDisponibles +
                ", prestadoVeces=" + contadorPrestamos +
                '}';
    }
}
