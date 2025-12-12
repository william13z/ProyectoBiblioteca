package utp.Ac.Pa.biblioteca.utils;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import utp.Ac.Pa.biblioteca.domain.Libro;

import utp.Ac.Pa.biblioteca.domain.Libro;

public class Reporte {

    // Libros más prestados (top N)
    public static void mostrarLibrosMasPrestados(List<Libro> libros, int top) {
        System.out.println("=== Libros más prestados ===");
        libros.stream()
                .sorted(Comparator.comparingInt(Libro::getContadorPrestamos).reversed())
                .limit(top)
                .forEach(System.out::println);
    }

    // Estadísticas por editorial
    public static void mostrarEstadisticasPorEditorial(List<Libro> libros) {
        System.out.println("=== Estadísticas por Editorial ===");
        Map<String, Long> conteoPorEditorial = libros.stream()
                .collect(Collectors.groupingBy(
                        l -> l.getEditorial().getNombre(),
                        Collectors.counting()
                ));

        for (Map.Entry<String, Long> entry : conteoPorEditorial.entrySet()) {
            System.out.println("Editorial: " + entry.getKey() + " - Cantidad de libros: " + entry.getValue());
        }
    }
}
