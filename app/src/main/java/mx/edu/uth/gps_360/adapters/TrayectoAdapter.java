package mx.edu.uth.gps_360.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import mx.edu.uth.gps_360.R;
import mx.edu.uth.gps_360.dto.Trayecto;

public class TrayectoAdapter extends RecyclerView.Adapter<TrayectoAdapter.TrayectoViewHolder> {

    public interface OnTrayectoClickListener {
        void onTrayectoClick(Trayecto trayecto);
    }

    public interface OnTrayectoAccionListener {
        void onAccion(Trayecto trayecto);
    }

    private final List<Trayecto> trayectos;
    private final OnTrayectoClickListener listener;
    private final OnTrayectoAccionListener listenerRenombrar;
    private final OnTrayectoAccionListener listenerEliminar;

    public TrayectoAdapter(List<Trayecto> trayectos,
                           OnTrayectoClickListener listener,
                           OnTrayectoAccionListener listenerRenombrar,
                           OnTrayectoAccionListener listenerEliminar) {
        this.trayectos = trayectos;
        this.listener = listener;
        this.listenerRenombrar = listenerRenombrar;
        this.listenerEliminar = listenerEliminar;
    }

    @NonNull
    @Override
    public TrayectoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_trayecto, parent, false);
        return new TrayectoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TrayectoViewHolder holder, int position) {
        Trayecto trayecto = trayectos.get(position);
        holder.bind(trayecto, listener, listenerRenombrar, listenerEliminar);
    }

    @Override
    public int getItemCount() {
        return trayectos != null ? trayectos.size() : 0;
    }

    public static class TrayectoViewHolder extends RecyclerView.ViewHolder {

        private final TextView tvNombre;
        private final TextView tvDetalle;
        private final ImageButton btnOpciones;
        private final SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy • hh:mm a", new Locale("es", "MX"));

        public TrayectoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvDetalle = itemView.findViewById(R.id.tvDetalle);
            btnOpciones = itemView.findViewById(R.id.btnOpciones);
        }

        public void bind(Trayecto trayecto,
                         OnTrayectoClickListener listener,
                         OnTrayectoAccionListener listenerRenombrar,
                         OnTrayectoAccionListener listenerEliminar) {
            tvNombre.setText(trayecto.getNombre() != null ? trayecto.getNombre() : "Sin nombre");

            Date fecha = trayecto.getFecha_creacion();
            String fechaTexto = (fecha != null) ? sdf.format(fecha) : "Sin fecha";
            tvDetalle.setText("Puntos: " + trayecto.getPuntos() + " • " + fechaTexto);

            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onTrayectoClick(trayecto);
                }
            });

            if (btnOpciones != null) {
                btnOpciones.setOnClickListener(v -> {
                    PopupMenu popup = new PopupMenu(v.getContext(), v);
                    popup.getMenu().add("Renombrar");
                    popup.getMenu().add("Eliminar");

                    popup.setOnMenuItemClickListener(item -> {
                        String opcion = item.getTitle() != null ? item.getTitle().toString() : "";
                        if ("Renombrar".equals(opcion) && listenerRenombrar != null) {
                            listenerRenombrar.onAccion(trayecto);
                            return true;
                        } else if ("Eliminar".equals(opcion) && listenerEliminar != null) {
                            listenerEliminar.onAccion(trayecto);
                            return true;
                        }
                        return false;
                    });

                    popup.show();
                });
            }
        }
    }
}