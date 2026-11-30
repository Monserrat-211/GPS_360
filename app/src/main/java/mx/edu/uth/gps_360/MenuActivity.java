package mx.edu.uth.gps_360;

import android.content.Intent;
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

        btnCapturar.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MenuActivity.this,
                    CapturaTrayectoActivity.class
            );

            startActivity(intent);

        });

        btnLista.setOnClickListener(v ->

                Toast.makeText(
                        MenuActivity.this,
                        "Lista de Trayectos",
                        Toast.LENGTH_SHORT
                ).show()

        );

        btnMapa.setOnClickListener(v ->

                Toast.makeText(
                        MenuActivity.this,
                        "Mapa",
                        Toast.LENGTH_SHORT
                ).show()

        );

        btnAcerca.setOnClickListener(v ->

                Toast.makeText(
                        MenuActivity.this,
                        "GPS 360 v1.0",
                        Toast.LENGTH_SHORT
                ).show()

        );
    }
}