package utp.Ac.Pa.biblioteca.sistema;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import utp.Ac.Pa.biblioteca.domain.Libro;
import utp.Ac.Pa.biblioteca.domain.Penalizacion;
import utp.Ac.Pa.biblioteca.domain.Prestamo;
import utp.Ac.Pa.biblioteca.domain.Usuario;
import utp.Ac.Pa.biblioteca.domain.Libro;
import utp.Ac.Pa.biblioteca.domain.Usuario;
import utp.Ac.Pa.biblioteca.domain.Prestamo;
import utp.Ac.Pa.biblioteca.domain.Penalizacion;
import utp.Ac.Pa.biblioteca.domain.Categoria;
import utp.Ac.Pa.biblioteca.domain.Editorial;

public class Biblioteca {
    private List<Libro> libros = new ArrayList<>();
    private List<Usuario> usuarios = new ArrayList<>();
    private List<Prestamo> prestamos = new ArrayList<>();
    private List<Penalizacion> penalizaciones = new ArrayList<>();
    private ConfiguracionSistema configuracion;

    public Biblioteca(ConfiguracionSistema configuracion) {
        this.configuracion = configuracion;
    }

    // --- Registro de libros y usuarios ---
    public void registrarLibro(Libro libro) {
        libros.add(libro);
    }

    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public Libro buscarLibroPorId(int id) {
        for (Libro l : libros) {
            if (l.getId() == id) return l;
        }
        return null;
    }

    public Usuario buscarUsuarioPorId(int id) {
        for (Usuario u : usuarios) {
            if (u.getId() == id) return u;
        }
        return null;
    }

    // --- Búsqueda ---
    public List<Libro> buscarPorAutor(String autor) {
        return libros.stream()
                .filter(l -> l.getAutor().equalsIgnoreCase(autor))
                .collect(Collectors.toList());
    }

    public List<Libro> buscarPorCategoria(String nombreCategoria) {
        return libros.stream()
                .filter(l -> l.getCategoria().getNombre().equalsIgnoreCase(nombreCategoria))
                .collect(Collectors.toList());
    }

    // --- Préstamos ---
    public Prestamo prestarLibro(int idPrestamo, int idLibro, int idUsuario) {
        Libro libro = buscarLibroPorId(idLibro);
        Usuario usuario = buscarUsuarioPorId(idUsuario);

        if (libro == null || usuario == null) {
            System.out.println("Libro o usuario no encontrado.");
            return null;
        }
        if (!usuario.isActivo()) {
            System.out.println("Usuario inactivo.");
            return null;
        }
        if (!libro.prestarEjemplar()) {
            System.out.println("No hay ejemplares disponibles.");
            return null;
        }

        LocalDate hoy = LocalDate.now();
        LocalDate limite = hoy.plusDays(configuracion.getDiasPrestamo());
        Prestamo p = new Prestamo(idPrestamo, libro, usuario, hoy, limite);
        prestamos.add(p);
        return p;
    }

    public void devolverLibro(int idPrestamo) {
        for (Prestamo p : prestamos) {
            if (p.getId() == idPrestamo && p.getFechaDevolucion() == null) {
                p.getLibro().devolverEjemplar();
                LocalDate hoy = LocalDate.now();
                p.marcarDevuelto(hoy);

                if (hoy.isAfter(p.getFechaLimite())) {
                    long diasRetraso = java.time.temporal.ChronoUnit.DAYS.between(p.getFechaLimite(), hoy);
                    double monto = diasRetraso * configuracion.getMultaPorDiaRetraso();
                    Penalizacion pen = new Penalizacion(
                            penalizaciones.size() + 1,
                            p.getUsuario(),
                            monto,
                            hoy,
                            hoy.plusDays(7),
                            "Retraso de " + diasRetraso + " días"
                    );
                    penalizaciones.add(pen);
                    p.asignarPenalizacion(pen);
                    System.out.println("Se generó penalización: " + pen);
                } else {
                    System.out.println("Devolución a tiempo, sin penalización.");
                }
                return;
            }
        }
        System.out.println("Préstamo no encontrado o ya devuelto.");
    }

    public List<Libro> getLibros() {
        return libros;
    }
    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public List<Prestamo> getPrestamos() {
        return prestamos;
    }

    public List<Penalizacion> getPenalizaciones() {
        return penalizaciones;
    }

    public ConfiguracionSistema getConfiguracion() {
        return configuracion;
    }
}
