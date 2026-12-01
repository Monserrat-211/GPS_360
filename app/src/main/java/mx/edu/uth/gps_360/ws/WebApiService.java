package mx.edu.uth.gps_360.ws;

import mx.edu.uth.gps_360.dto.CoordenadaResponse;
import mx.edu.uth.gps_360.dto.CoordenadasTrayectoResponse;
import mx.edu.uth.gps_360.dto.TrayectoResponse;
import mx.edu.uth.gps_360.dto.UsuarioResponse;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface WebApiService {

    @GET("login.php")
    Call<UsuarioResponse> validaAcceso(
            @Query("user") String username,
            @Query("pass") String password
    );
    @GET("guardar_coordenada.php")
    Call<CoordenadaResponse> guardarCoordenada(
            @Query("usuario") String usuario,
            @Query("trayecto") String trayecto,
            @Query("latitud") double latitud,
            @Query("longitud") double longitud
    );

    @GET("listar_trayectos.php")
    Call<TrayectoResponse> ConsultarTrayectos(
            @Query("usuario") String usuario
    );
    @GET("obtener_coordenadas.php")
    Call<CoordenadasTrayectoResponse> consultarCoordenadas(
            @Query("usuario") String usuario,
            @Query("trayecto") String trayecto
    );
    @GET("eliminar_trayecto.php")
    Call<CoordenadasTrayectoResponse> EliminarTrayecto(
            @Query("trayecto") String trayecto

    );
}