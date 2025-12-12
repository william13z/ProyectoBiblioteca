package utp.Ac.Pa.biblioteca.domain;

import java.time.LocalDate;

public class Penalizacion {
    private int id;
    private Usuario usuario;
    private double monto;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String motivo;

    public Penalizacion(int id, Usuario usuario, double monto,
                        LocalDate fechaInicio, LocalDate fechaFin, String motivo) {
        this.id = id;
        this.usuario = usuario;
        this.monto = monto;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.motivo = motivo;
    }

    public int getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public double getMonto() {
        return monto;
    }

    @Override
    public String toString() {
        return "Penalizacion{" +
                "id=" + id +
                ", usuario=" + usuario.getNombre() +
                ", monto=" + monto +
                ", desde=" + fechaInicio +
                ", hasta=" + fechaFin +
                ", motivo='" + motivo + '\'' +
                '}';
    }
}
