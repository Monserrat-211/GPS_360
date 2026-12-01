package mx.edu.uth.gps_360;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;

import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.BoundingBox;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;
import org.osmdroid.views.overlay.Polyline;

import java.util.ArrayList;
import java.util.List;

import mx.edu.uth.gps_360.dto.CoordenadasTrayectoResponse;
import mx.edu.uth.gps_360.dto.PuntoCoordenada;
import mx.edu.uth.gps_360.ws.WebApiAdapter;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MapaTrayectoActivity extends AppCompatActivity {

    protected MapView mapa;
    protected TextView tvTituloTrayecto;
    protected TextView tvInfoRecorrido;
    protected final List<GeoPoint> puntosRuta = new ArrayList<>();

    private int idUsuario;
    private String nombreTrayecto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Configuration.getInstance().setUserAgentValue(getPackageName());
        Configuration.getInstance().setOsmdroidBasePath(getCacheDir());
        setContentView(R.layout.activity_mapa_trayecto);

        tvTituloTrayecto = findViewById(R.id.tvTituloTrayecto);
        tvInfoRecorrido = findViewById(R.id.tvInfoRecorrido);
        mapa = findViewById(R.id.mapa);

        mapa.setTileSource(TileSourceFactory.MAPNIK);
        mapa.setMultiTouchControls(true);

        idUsuario = getIntent().getIntExtra("id_usuario", 1);
        nombreTrayecto = getIntent().getStringExtra("trayecto");
        if (nombreTrayecto == null) nombreTrayecto = "";

        tvTituloTrayecto.setText("Trayecto: " + nombreTrayecto);

        cargarRuta();

        findViewById(R.id.fabCentrarRuta).setOnClickListener(v -> {
            centrarRuta();
            Toast.makeText(this, "Ruta centrada", Toast.LENGTH_SHORT).show();
        });
    }

    private void cargarRuta() {
        WebApiAdapter.getApiService()
                .consultarCoordenadas(idUsuario, nombreTrayecto)
                .enqueue(new Callback<CoordenadasTrayectoResponse>() {
                    @Override
                    public void onResponse(@NonNull Call<CoordenadasTrayectoResponse> call,
                                           @NonNull Response<CoordenadasTrayectoResponse> response) {
                        CoordenadasTrayectoResponse body = response.body();
                        if (response.isSuccessful() && body != null && body.isEncontrado()
                                && body.getCoordenadas() != null && !body.getCoordenadas().isEmpty()) {
                            dibujarRutaPersonalizada(body.getCoordenadas());
                        } else {
                            tvInfoRecorrido.setText("Sin coordenadas registradas");
                        }
                    }

                    @Override
                    public void onFailure(@NonNull Call<CoordenadasTrayectoResponse> call, @NonNull Throwable t) {
                        tvInfoRecorrido.setText("Error de conexión con el servidor");
                        Toast.makeText(MapaTrayectoActivity.this, "No se pudo cargar el mapa", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    protected void dibujarRutaPersonalizada(List<PuntoCoordenada> lista) {
        puntosRuta.clear();
        mapa.getOverlays().clear();

        for (PuntoCoordenada p : lista) {
            puntosRuta.add(new GeoPoint(p.getLatitud(), p.getLongitud()));
        }

        // Línea personalizada en color azul vibrante con bordes redondeados
        Polyline linea = new Polyline(mapa);
        linea.setPoints(puntosRuta);
        linea.getOutlinePaint().setColor(Color.parseColor("#1E88E5"));
        linea.getOutlinePaint().setStrokeWidth(12f);
        mapa.getOverlays().add(linea);

        GeoPoint inicio = puntosRuta.get(0);
        Marker marcadorInicio = new Marker(mapa);
        marcadorInicio.setPosition(inicio);
        marcadorInicio.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
        marcadorInicio.setTitle("Inicio del recorrido");
        marcadorInicio.setSnippet(String.format("Lat: %.5f, Lon: %.5f", inicio.getLatitude(), inicio.getLongitude()));
        marcadorInicio.setIcon(crearIconoColoreado(Color.parseColor("#2E7D32")));
        mapa.getOverlays().add(marcadorInicio);

        GeoPoint fin = puntosRuta.get(puntosRuta.size() - 1);
        Marker marcadorFin = new Marker(mapa);
        marcadorFin.setPosition(fin);
        marcadorFin.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
        marcadorFin.setTitle("Fin del recorrido");
        marcadorFin.setSnippet(String.format("Lat: %.5f, Lon: %.5f", fin.getLatitude(), fin.getLongitude()));
        marcadorFin.setIcon(crearIconoColoreado(Color.parseColor("#C62828")));
        mapa.getOverlays().add(marcadorFin);

        tvInfoRecorrido.setText("Puntos registrados: " + puntosRuta.size());
        centrarRuta();
    }
    private void mostrarEstadisticas(List<PuntoCoordenada> lista) {
        double distanciaMetros = 0.0;
        for (int i = 0; i < puntosRuta.size() - 1; i++) {
            distanciaMetros += puntosRuta.get(i).distanceToAsDouble(puntosRuta.get(i + 1));
        }

        String textoDistancia = distanciaMetros >= 1000
                ? String.format(java.util.Locale.getDefault(), "%.2f km", distanciaMetros / 1000.0)
                : String.format(java.util.Locale.getDefault(), "%.0f m", distanciaMetros);

        int minutosEstimados = Math.max(1, (int) Math.round((distanciaMetros / 1000.0) / 30.0 * 60.0));
        String textoDuracion = minutosEstimados >= 60
                ? (minutosEstimados / 60) + " h " + (minutosEstimados % 60) + " min"
                : minutosEstimados + " min";

        mostrarEstadisticas(lista);
    }

    private Drawable crearIconoColoreado(int color) {
        Drawable base = ContextCompat.getDrawable(this, org.osmdroid.library.R.drawable.marker_default);
        if (base != null) {
            Drawable copia = DrawableCompat.wrap(base.mutate());
            DrawableCompat.setTint(copia, color);
            return copia;
        }
        return null;
    }

    protected void centrarRuta() {
        if (puntosRuta.isEmpty()) return;
        mapa.post(() -> {
            if (puntosRuta.size() == 1) {
                mapa.getController().setZoom(17.0);
                mapa.getController().setCenter(puntosRuta.get(0));
            } else {
                BoundingBox caja = BoundingBox.fromGeoPoints(puntosRuta);
                mapa.zoomToBoundingBox(caja, true, 100);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mapa != null) mapa.onResume();
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (mapa != null) mapa.onPause();
    }
}