package utp.Ac.Pa.biblioteca.sistema;

public class ConfiguracionSistema {
    private int diasPrestamo;
    private double multaPorDiaRetraso;

    public ConfiguracionSistema(int diasPrestamo, double multaPorDiaRetraso) {
        this.diasPrestamo = diasPrestamo;
        this.multaPorDiaRetraso = multaPorDiaRetraso;
    }

    public int getDiasPrestamo() {
        return diasPrestamo;
    }

    public void setDiasPrestamo(int diasPrestamo) {
        this.diasPrestamo = diasPrestamo;
    }

    public double getMultaPorDiaRetraso() {
        return multaPorDiaRetraso;
    }

    public void setMultaPorDiaRetraso(double multaPorDiaRetraso) {
        this.multaPorDiaRetraso = multaPorDiaRetraso;
    }

    @Override
    public String toString() {
        return "ConfiguracionSistema{" +
                "diasPrestamo=" + diasPrestamo +
                ", multaPorDiaRetraso=" + multaPorDiaRetraso +
                '}';
    }
}
