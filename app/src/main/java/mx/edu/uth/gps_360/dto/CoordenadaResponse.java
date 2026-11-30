package mx.edu.uth.gps_360.dto;

import com.google.gson.annotations.SerializedName;

public class CoordenadaResponse {

    private boolean guardado;

    private String mensaje;

    @SerializedName("trayecto_id")
    private int trayectoId;

    public CoordenadaResponse() {
    }

    public boolean isGuardado() {
        return guardado;
    }

    public void setGuardado(boolean guardado) {
        this.guardado = guardado;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public int getTrayectoId() {
        return trayectoId;
    }

    public void setTrayectoId(int trayectoId) {
        this.trayectoId = trayectoId;
    }
}