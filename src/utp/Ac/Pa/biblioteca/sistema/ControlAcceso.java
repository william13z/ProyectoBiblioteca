package utp.Ac.Pa.biblioteca.sistema;

public class ControlAcceso {
    private String usuarioAdmin;
    private String contrasenaAdmin;

    public ControlAcceso(String usuarioAdmin, String contrasenaAdmin) {
        this.usuarioAdmin = usuarioAdmin;
        this.contrasenaAdmin = contrasenaAdmin;
    }

    public boolean login(String usuario, String contrasena) {
        return this.usuarioAdmin.equals(usuario) && this.contrasenaAdmin.equals(contrasena);
    }

    public void cambiarContrasena(String nuevaContrasena) {
        this.contrasenaAdmin = nuevaContrasena;
    }
}
