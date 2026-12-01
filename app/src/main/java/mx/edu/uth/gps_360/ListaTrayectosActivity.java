package mx.edu.uth.gps_360;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import mx.edu.uth.gps_360.adapters.TrayectoAdapter;
import mx.edu.uth.gps_360.dto.Trayecto;
import mx.edu.uth.gps_360.dto.TrayectoResponse;
import mx.edu.uth.gps_360.ws.WebApiAdapter;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ListaTrayectosActivity extends AppCompatActivity {

    private RecyclerView rvTrayectos;
    private ProgressBar progress;
    private TextView tvMensaje;
    private TextView tvOrdenActual;
    private SearchView svBuscarTrayecto;
    private ImageButton btnOrdenarFecha;

    private TrayectoAdapter adapter;
    private final List<Trayecto> listaOriginal = new ArrayList<>();
    private final List<Trayecto> listaFiltrada = new ArrayList<>();

    private String usuario;
    private boolean masRecientesPrimero = true;
    private String textoBusquedaActual = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lista_trayectos_activity);

        rvTrayectos = findViewById(R.id.rvTrayectos);
        progress = findViewById(R.id.progress);
        tvMensaje = findViewById(R.id.tvMensaje);
        tvOrdenActual = findViewById(R.id.tvOrdenActual);
        svBuscarTrayecto = findViewById(R.id.svBuscarTrayecto);
        btnOrdenarFecha = findViewById(R.id.btnOrdenarFecha);

        rvTrayectos.setLayoutManager(new LinearLayoutManager(this));

        adapter = new TrayectoAdapter(
                listaFiltrada,
                this::abrirTrayecto,
                this::mostrarDialogoRenombrar,
                this::confirmarEliminarTrayecto
        );
        rvTrayectos.setAdapter(adapter);

        usuario = getIntent().getStringExtra("usuario");
        if (usuario == null) {
            usuario = ""; // Si llega vacío, el PHP te mostrará todos los trayectos
        }

        configurarBuscador();
        configurarOrdenamiento();
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarTrayectos();
    }

    private void configurarBuscador() {
        if (svBuscarTrayecto == null) return;

        svBuscarTrayecto.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                textoBusquedaActual = query != null ? query.trim() : "";
                aplicarFiltroYOrden();
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                textoBusquedaActual = newText != null ? newText.trim() : "";
                aplicarFiltroYOrden();
                return true;
            }
        });
    }

    private void configurarOrdenamiento() {
        if (btnOrdenarFecha == null) return;

        btnOrdenarFecha.setOnClickListener(v -> {
            masRecientesPrimero = !masRecientesPrimero;
            if (tvOrdenActual != null) {
                tvOrdenActual.setText(masRecientesPrimero
                        ? "Orden: Más recientes primero"
                        : "Orden: Más antiguos primero");
            }
            aplicarFiltroYOrden();
        });
    }

    private void cargarTrayectos() {
        progress.setVisibility(View.VISIBLE);
        tvMensaje.setVisibility(View.GONE);

        WebApiAdapter.getApiService()
                .ConsultarTrayectos(usuario)
                .enqueue(new Callback<TrayectoResponse>() {
                    @Override
                    public void onResponse(@NonNull Call<TrayectoResponse> call,
                                           @NonNull Response<TrayectoResponse> response) {
                        progress.setVisibility(View.GONE);
                        TrayectoResponse body = response.body();

                        if (response.isSuccessful() && body != null && body.isEncontrado()) {
                            listaOriginal.clear();
                            listaOriginal.addAll(body.getTrayectos());
                            tvMensaje.setVisibility(View.GONE);
                            aplicarFiltroYOrden();
                        } else {
                            listaOriginal.clear();
                            listaFiltrada.clear();
                            adapter.notifyDataSetChanged();
                            mostrarMensaje("Aún no tienes trayectos registrados");
                        }
                    }

                    @Override
                    public void onFailure(@NonNull Call<TrayectoResponse> call,
                                          @NonNull Throwable t) {
                        progress.setVisibility(View.GONE);
                        listaOriginal.clear();
                        listaFiltrada.clear();
                        adapter.notifyDataSetChanged();
                        mostrarMensaje("Error de conexión con el servidor ");
                    }
                });
    }

    private void mostrarDialogoRenombrar(Trayecto trayecto) {
        if (trayecto == null) return;

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Renombrar trayecto");

        final EditText input = new EditText(this);
        input.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_SENTENCES);
        input.setText(trayecto.getNombre());
        input.setSelection(input.getText().length());
        int padding = (int) (16 * getResources().getDisplayMetrics().density);
        input.setPadding(padding, padding, padding, padding);
        builder.setView(input);

        builder.setPositiveButton("Guardar", (dialog, which) -> {
            String nuevoNombre = input.getText().toString().trim();
            if (nuevoNombre.isEmpty()) {
                Toast.makeText(this, "El nombre no puede estar vacío", Toast.LENGTH_SHORT).show();
                return;
            }
            trayecto.setNombre(nuevoNombre);
            aplicarFiltroYOrden();
            Toast.makeText(this, "Nombre actualizado", Toast.LENGTH_SHORT).show();
        });

        builder.setNegativeButton("Cancelar", (dialog, which) -> dialog.cancel());
        builder.show();
    }

    private void confirmarEliminarTrayecto(Trayecto trayecto) {
        if (trayecto == null) return;

        new AlertDialog.Builder(this)
                .setTitle("Eliminar trayecto")
                .setMessage("¿Deseas eliminar \"" + trayecto.getNombre() + "\"?")
                .setPositiveButton("Eliminar", (DialogInterface dialog, int which) -> {
                    listaOriginal.remove(trayecto);
                    aplicarFiltroYOrden();
                    if (listaOriginal.isEmpty()) {
                        mostrarMensaje("Aún no tienes trayectos registrados");
                    }
                    Toast.makeText(this, "Trayecto eliminado", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private void aplicarFiltroYOrden() {
        listaFiltrada.clear();

        String filtro = textoBusquedaActual.toLowerCase(Locale.ROOT);
        for (Trayecto t : listaOriginal) {
            String nombre = t.getNombre() != null ? t.getNombre().toLowerCase(Locale.ROOT) : "";
            if (filtro.isEmpty() || nombre.contains(filtro)) {
                listaFiltrada.add(t);
            }
        }

        Collections.sort(listaFiltrada, (t1, t2) -> {
            Date f1 = t1.getFecha_creacion();
            Date f2 = t2.getFecha_creacion();

            if (f1 == null && f2 == null) return 0;
            if (f1 == null) return 1;
            if (f2 == null) return -1;

            return masRecientesPrimero ? f2.compareTo(f1) : f1.compareTo(f2);
        });

        adapter.notifyDataSetChanged();

        if (listaFiltrada.isEmpty() && !listaOriginal.isEmpty()) {
            mostrarMensaje("No hay trayectos que coincidan con \"" + textoBusquedaActual + "\"");
        } else if (!listaFiltrada.isEmpty()) {
            tvMensaje.setVisibility(View.GONE);
        }
    }

    private void mostrarMensaje(String texto) {
        tvMensaje.setText(texto);
        tvMensaje.setVisibility(View.VISIBLE);
    }

    private void abrirTrayecto(Trayecto trayecto) {
        Intent intent = new Intent(ListaTrayectosActivity.this, MapaTrayectoActivity.class);
        intent.putExtra("usuario", usuario != null ? usuario : "");
        intent.putExtra("trayecto", trayecto.getNombre());
        startActivity(intent);
    }
}