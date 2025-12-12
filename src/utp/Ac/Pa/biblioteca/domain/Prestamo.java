package utp.Ac.Pa.biblioteca.domain;

import java.time.LocalDate;

public class Prestamo {
    private int id;
    private Libro libro;
    private Usuario usuario;
    private LocalDate fechaPrestamo;
    private LocalDate fechaLimite;
    private LocalDate fechaDevolucion;
    private Penalizacion penalizacion;

    public Prestamo(int id, Libro libro, Usuario usuario, LocalDate fechaPrestamo, LocalDate fechaLimite) {
        this.id = id;
        this.libro = libro;
        this.usuario = usuario;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaLimite = fechaLimite;
    }

    public int getId() {
        return id;
    }

    public Libro getLibro() {
        return libro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public LocalDate getFechaLimite() {
        return fechaLimite;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public Penalizacion getPenalizacion() {
        return penalizacion;
    }

    public void marcarDevuelto(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public void asignarPenalizacion(Penalizacion penalizacion) {
        this.penalizacion = penalizacion;
    }

    @Override
    public String toString() {
        return "Prestamo{" +
                "id=" + id +
                ", libro=" + libro.getTitulo() +
                ", usuario=" + usuario.getNombre() +
                ", prestado=" + fechaPrestamo +
                ", limite=" + fechaLimite +
                ", devuelto=" + fechaDevolucion +
                ", penalizacion=" + (penalizacion != null ? penalizacion.getMonto() : 0) +
                '}';
    }
}
