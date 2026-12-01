package mx.edu.uth.gps_360.dto;

import java.util.List;

public class CoordenadasTrayectoResponse {
    private boolean encontrado;
    private List<PuntoCoordenada> coordenadas;

    public boolean isEncontrado() {
        return encontrado;
    }

    public List<PuntoCoordenada> getCoordenadas() {
        return coordenadas;
    }
}