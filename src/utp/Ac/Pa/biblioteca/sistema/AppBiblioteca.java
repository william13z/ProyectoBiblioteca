package utp.Ac.Pa.biblioteca.sistema;

import java.util.List;
import java.util.Scanner;
import utp.Ac.Pa.biblioteca.domain.Libro;
import utp.Ac.Pa.biblioteca.domain.Usuario;
import utp.Ac.Pa.biblioteca.utils.Reporte;
import utp.Ac.Pa.biblioteca.domain.Categoria;
import utp.Ac.Pa.biblioteca.domain.Editorial;
import utp.Ac.Pa.biblioteca.domain.Libro;
import utp.Ac.Pa.biblioteca.domain.Prestamo;
import utp.Ac.Pa.biblioteca.domain.Usuario;

public class AppBiblioteca {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Control de acceso
        ControlAcceso controlAcceso = new ControlAcceso("admin", "1234");

        System.out.println("=== Sistema de Gestión de Biblioteca Académica ===");
        System.out.print("Usuario: ");
        String user = sc.nextLine();
        System.out.print("Contraseña: ");
        String pass = sc.nextLine();

        if (!controlAcceso.login(user, pass)) {
            System.out.println("Acceso denegado.");
            sc.close();
            return;
        }

        // Configuración inicial
        ConfiguracionSistema config = new ConfiguracionSistema(7, 0.50); // 7 días, $0.50 por día de retraso
        Biblioteca biblioteca = new Biblioteca(config);

        int opcion;
        do {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Registrar libro");
            System.out.println("2. Registrar usuario");
            System.out.println("3. Realizar préstamo");
            System.out.println("4. Devolver libro");
            System.out.println("5. Buscar libros por autor");
            System.out.println("6. Buscar libros por categoría");
            System.out.println("7. Reporte: libros más prestados");
            System.out.println("8. Estadísticas por editorial");
            System.out.println("9. Ver configuración del sistema");
            System.out.println("10. Cambiar configuración del sistema");
            System.out.println("11. Listar usuarios registrados");
            System.out.println("12. Listar libros registrados");
            System.out.println("13. Listar préstamos realizados");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: debe ingresar un número válido.");
                opcion = -1; // fuerza opción inválida
            }


            switch (opcion) {
                case 1 -> registrarLibro(sc, biblioteca);
                case 2 -> registrarUsuario(sc, biblioteca);
                case 3 -> realizarPrestamo(sc, biblioteca);
                case 4 -> devolverLibro(sc, biblioteca);
                case 5 -> buscarPorAutor(sc, biblioteca);
                case 6 -> buscarPorCategoria(sc, biblioteca);
                case 7 -> Reporte.mostrarLibrosMasPrestados(biblioteca.getLibros(), 5);
                case 8 -> Reporte.mostrarEstadisticasPorEditorial(biblioteca.getLibros());
                case 9 -> System.out.println(biblioteca.getConfiguracion());
                case 10 -> cambiarConfiguracion(sc, biblioteca);
                case 11 -> listarUsuarios(biblioteca);
                case 12 -> listarLibros(biblioteca);
                case 13 -> listarPrestamos(biblioteca);
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción inválida.");
            }

        } while (opcion != 0);

        sc.close();
    }

    private static void registrarLibro(Scanner sc, Biblioteca biblioteca) {
        try {
            System.out.println("\n--- Registrar Libro ---");
            System.out.print("ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Título: ");
            String titulo = sc.nextLine();

            System.out.print("Autor: ");
            String autor = sc.nextLine();

            System.out.print("Categoría: ");
            String catNombre = sc.nextLine();

            System.out.print("Editorial: ");
            String edNombre = sc.nextLine();

            System.out.print("Año publicación: ");
            int anio = Integer.parseInt(sc.nextLine());

            System.out.print("Total de ejemplares: ");
            int total = Integer.parseInt(sc.nextLine());

            Categoria categoria = new Categoria(catNombre);
            Editorial editorial = new Editorial(edNombre);
            Libro libro = new Libro(id, titulo, autor, categoria, editorial, anio, total);

            biblioteca.registrarLibro(libro);
            System.out.println("Libro registrado correctamente.");

        } catch (NumberFormatException e) {
            System.out.println("Error: los campos numéricos deben contener solo números.");
        } catch (Exception e) {
            System.out.println("Error inesperado al registrar el libro.");
        }
    }

    private static void registrarUsuario(Scanner sc, Biblioteca biblioteca) {
        try {
            System.out.println("\n--- Registrar Usuario ---");
            System.out.print("ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Tipo (Estudiante/Profesor/etc.): ");
            String tipo = sc.nextLine();

            Usuario usuario = new Usuario(id, nombre, tipo);
            biblioteca.registrarUsuario(usuario);

            System.out.println("Usuario registrado correctamente.");

        } catch (NumberFormatException e) {
            System.out.println("Error: el ID del usuario debe ser numérico.");
        } catch (Exception e) {
            System.out.println("Error inesperado al registrar el usuario.");
        }
    }

    private static void realizarPrestamo(Scanner sc, Biblioteca biblioteca) {
        try {
            System.out.println("\n--- Realizar Préstamo ---");
            System.out.print("ID del préstamo: ");
            int idPrestamo = Integer.parseInt(sc.nextLine());

            System.out.print("ID del libro: ");
            int idLibro = Integer.parseInt(sc.nextLine());

            System.out.print("ID del usuario: ");
            int idUsuario = Integer.parseInt(sc.nextLine());

            biblioteca.prestarLibro(idPrestamo, idLibro, idUsuario);

        } catch (NumberFormatException e) {
            System.out.println("Error: los IDs deben ser valores numéricos.");
        } catch (Exception e) {
            System.out.println("Error inesperado al realizar el préstamo.");
        }
    }

    private static void devolverLibro(Scanner sc, Biblioteca biblioteca) {
        try {
            System.out.println("\n--- Devolver Libro ---");
            System.out.print("ID del préstamo: ");
            int idPrestamo = Integer.parseInt(sc.nextLine());

            biblioteca.devolverLibro(idPrestamo);

        } catch (NumberFormatException e) {
            System.out.println("Error: el ID del préstamo debe ser numérico.");
        } catch (Exception e) {
            System.out.println("Error inesperado al devolver el libro.");
        }
    }

    private static void buscarPorAutor(Scanner sc, Biblioteca biblioteca) {
        System.out.println("\n--- Buscar por Autor ---");
        System.out.print("Autor: ");
        String autor = sc.nextLine();
        List<Libro> resultado = biblioteca.buscarPorAutor(autor);
        if (resultado.isEmpty()) {
            System.out.println("No se encontraron libros de ese autor.");
        } else {
            resultado.forEach(System.out::println);
        }
    }

    private static void buscarPorCategoria(Scanner sc, Biblioteca biblioteca) {
        System.out.println("\n--- Buscar por Categoría ---");
        System.out.print("Categoría: ");
        String categoria = sc.nextLine();
        List<Libro> resultado = biblioteca.buscarPorCategoria(categoria);
        if (resultado.isEmpty()) {
            System.out.println("No se encontraron libros en esa categoría.");
        } else {
            resultado.forEach(System.out::println);
        }
    }

    private static void cambiarConfiguracion(Scanner sc, Biblioteca biblioteca) {
        System.out.println("\n--- Cambiar Configuración del Sistema ---");
        System.out.print("Nuevos días de préstamo: ");
        int dias = Integer.parseInt(sc.nextLine());
        System.out.print("Nueva multa por día de retraso: ");
        double multa = Double.parseDouble(sc.nextLine());

        biblioteca.getConfiguracion().setDiasPrestamo(dias);
        biblioteca.getConfiguracion().setMultaPorDiaRetraso(multa);

        System.out.println("Configuración actualizada.");
    }
    private static void listarUsuarios(Biblioteca biblioteca) {
        System.out.println("\n--- Usuarios registrados ---");
        if (biblioteca.getUsuarios().isEmpty()) {
            System.out.println("No hay usuarios registrados.");
        } else {
            for (Usuario u : biblioteca.getUsuarios()) {
                System.out.println(u);
            }
        }
    }

    private static void listarLibros(Biblioteca biblioteca) {
        System.out.println("\n--- Libros registrados ---");
        if (biblioteca.getLibros().isEmpty()) {
            System.out.println("No hay libros registrados.");
        } else {
            for (Libro l : biblioteca.getLibros()) {
                System.out.println(l);
            }
        }
    }
    private static void listarPrestamos(Biblioteca biblioteca) {
        System.out.println("\n--- Préstamos realizados ---");
        if (biblioteca.getPrestamos().isEmpty()) {
            System.out.println("No hay préstamos registrados.");
        } else {
            for (Prestamo p : biblioteca.getPrestamos()) {
                System.out.println(
                    "ID: " + p.getId() +
                    " | Libro: " + p.getLibro().getTitulo() +
                    " | Usuario: " + p.getUsuario().getNombre()
                );
            }
        }
    }


}
