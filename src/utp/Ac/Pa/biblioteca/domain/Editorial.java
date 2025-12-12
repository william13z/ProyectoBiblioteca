package utp.Ac.Pa.biblioteca.domain;

public class Editorial {
    private String nombre;

    public Editorial(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
