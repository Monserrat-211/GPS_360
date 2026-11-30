package mx.edu.uth.gps_360.dto;

public class UsuarioResponse {

    private boolean acceso;
    private String mensaje;

    public UsuarioResponse() {
    }

    public boolean isAcceso() {
        return acceso;
    }

    public void setAcceso(boolean acceso) {
        this.acceso = acceso;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}