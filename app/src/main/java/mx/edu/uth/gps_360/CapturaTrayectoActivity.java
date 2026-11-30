package mx.edu.uth.gps_360;

import android.Manifest;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.Priority;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

public class CapturaTrayectoActivity extends AppCompatActivity {

    private EditText edtNombreTrayecto;

    private TextView txtTiempo;
    private TextView txtDistancia;
    private TextView txtPuntos;

    private Button btnIniciar;
    private Button btnPausar;
    private Button btnReanudar;
    private Button btnGuardar;

    private Handler handler = new Handler();

    private long tiempoInicio;

    private boolean capturando = false;
    private boolean pausado = false;

    private int totalPuntos = 0;

    private float distanciaTotal = 0;

    private Location ultimaUbicacion = null;

    private FusedLocationProviderClient fusedLocationClient;

    private LocationCallback locationCallback;

    private String usuario = "admin";

    private String nombreTrayecto = "";
    private static final String URL_GUARDAR = "https://davidromero.io/danielperez/ws_app/ws/guardar_coordenada.php";

    private Runnable cronometro = new Runnable() {
        @Override
        public void run() {

            if (capturando && !pausado) {

                long tiempoActual =
                        System.currentTimeMillis()
                                - tiempoInicio;

                int segundos =
                        (int) (tiempoActual / 1000);

                int minutos =
                        segundos / 60;

                int horas =
                        minutos / 60;

                segundos %= 60;
                minutos %= 60;

                txtTiempo.setText(
                        String.format(
                                "Tiempo: %02d:%02d:%02d",
                                horas,
                                minutos,
                                segundos
                        )
                );

                handler.postDelayed(this, 1000);
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_captura_trayecto);

        fusedLocationClient =
                LocationServices.getFusedLocationProviderClient(this);

        edtNombreTrayecto =
                findViewById(R.id.edtNombreTrayecto);

        txtTiempo =
                findViewById(R.id.txtTiempo);

        txtDistancia =
                findViewById(R.id.txtDistancia);

        txtPuntos =
                findViewById(R.id.txtPuntos);

        btnIniciar =
                findViewById(R.id.btnIniciar);

        btnPausar =
                findViewById(R.id.btnPausar);

        btnReanudar =
                findViewById(R.id.btnReanudar);

        btnGuardar =
                findViewById(R.id.btnGuardar);

        btnIniciar.setOnClickListener(v -> {

            nombreTrayecto =
                    edtNombreTrayecto
                            .getText()
                            .toString()
                            .trim();

            if (nombreTrayecto.isEmpty()) {

                edtNombreTrayecto.setError(
                        "Ingrese un nombre para el trayecto"
                );

                return;
            }

            capturando = true;
            pausado = false;

            tiempoInicio =
                    System.currentTimeMillis();

            totalPuntos = 0;
            distanciaTotal = 0;

            ultimaUbicacion = null;

            txtPuntos.setText("Puntos: 0");
            txtDistancia.setText("Distancia: 0 m");

            handler.post(cronometro);

            iniciarGPS();

        });

        btnPausar.setOnClickListener(v -> {

            pausado = true;

            if (locationCallback != null) {

                fusedLocationClient.removeLocationUpdates(
                        locationCallback
                );
            }

        });

        btnReanudar.setOnClickListener(v -> {

            pausado = false;

            handler.post(cronometro);

            iniciarGPS();

        });

        btnGuardar.setOnClickListener(v -> {

            capturando = false;
            pausado = false;

            if (locationCallback != null) {

                fusedLocationClient.removeLocationUpdates(
                        locationCallback
                );
            }

            totalPuntos = 0;

            distanciaTotal = 0;

            ultimaUbicacion = null;

            nombreTrayecto = "";

            edtNombreTrayecto.setText("");

            txtTiempo.setText(
                    "Tiempo: 00:00:00"
            );

            txtDistancia.setText(
                    "Distancia: 0 m"
            );

            txtPuntos.setText(
                    "Puntos: 0"
            );

            Toast.makeText(
                    CapturaTrayectoActivity.this,
                    "Trayecto guardado correctamente",
                    Toast.LENGTH_LONG
            ).show();

        });
    }

    private void iniciarGPS() {

        LocationRequest locationRequest =
                new LocationRequest.Builder(
                        Priority.PRIORITY_HIGH_ACCURACY,
                        5000
                ).build();

        locationCallback =
                new LocationCallback() {

                    @Override
                    public void onLocationResult(
                            LocationResult locationResult) {

                        if (locationResult == null) {
                            return;
                        }

                        for (Location location :
                                locationResult.getLocations()) {

                            agregarPuntoGPS(location);
                        }
                    }
                };

        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{
                            Manifest.permission.ACCESS_FINE_LOCATION
                    },
                    100
            );

            return;
        }

        fusedLocationClient.requestLocationUpdates(
                locationRequest,
                locationCallback,
                getMainLooper()
        );
    }

    private void agregarPuntoGPS(Location location) {

        if (!capturando || pausado) {
            return;
        }

        totalPuntos++;

        txtPuntos.setText(
                "Puntos: " + totalPuntos
        );

        if (ultimaUbicacion != null) {

            distanciaTotal +=
                    ultimaUbicacion.distanceTo(location);

            txtDistancia.setText(
                    String.format(
                            "Distancia: %.2f m",
                            distanciaTotal
                    )
            );
        }

        guardarCoordenada(
                location.getLatitude(),
                location.getLongitude()
        );
        ultimaUbicacion = location;
    }
    private void guardarCoordenada(
            double latitud,
            double longitud) {

        String url =
                URL_GUARDAR
                        + "?usuario=" + usuario
                        + "&trayecto=" + nombreTrayecto
                        + "&latitud=" + latitud
                        + "&longitud=" + longitud;

        RequestQueue queue =
                Volley.newRequestQueue(this);

        StringRequest request =
                new StringRequest(
                        Request.Method.GET,
                        url,
                        response -> {

                        },
                        error -> {

                        });

        queue.add(request);
    }

    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            @NonNull String[] permissions,
            @NonNull int[] grantResults) {

        super.onRequestPermissionsResult(
                requestCode,
                permissions,
                grantResults
        );

        if (requestCode == 100) {

            if (grantResults.length > 0 &&
                    grantResults[0]
                            == PackageManager.PERMISSION_GRANTED) {

                iniciarGPS();
            }
        }
    }
}