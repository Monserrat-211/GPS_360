package mx.edu.uth.gps_360.dto;

import com.google.gson.annotations.SerializedName;

public class PuntoCoordenada {
    private double latitud;
    private double longitud;

    @SerializedName("fecha_actualizacion")
    private String fechaActualizacion;

    public double getLatitud() {
        return latitud;
    }

    public double getLongitud() {
        return longitud;
    }

    public String getFechaActualizacion() {
        return fechaActualizacion;
    }
}