package mx.edu.uth.gps_360;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    private Button btnCapturar;
    private Button btnLista;
    private Button btnMapa;
    private Button btnAcerca;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        btnCapturar = findViewById(R.id.btnCapturar);
        btnLista = findViewById(R.id.btnLista);
        btnMapa = findViewById(R.id.btnMapa);
        btnAcerca = findViewById(R.id.btnAcerca);

        btnCapturar.setOnClickListener(v ->
                Toast.makeText(this, "Capturar Trayecto", Toast.LENGTH_SHORT).show());

        btnLista.setOnClickListener(v ->
                Toast.makeText(this, "Lista de Trayectos", Toast.LENGTH_SHORT).show());

        btnMapa.setOnClickListener(v ->
                Toast.makeText(this, "Mapa", Toast.LENGTH_SHORT).show());

        btnAcerca.setOnClickListener(v ->
                Toast.makeText(this, "GPS 360 v1.0", Toast.LENGTH_SHORT).show());
    }
}