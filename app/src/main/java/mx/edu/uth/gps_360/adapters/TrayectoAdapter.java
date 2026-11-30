package mx.edu.uth.gps_360.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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

    private final List<Trayecto> trayectos;
    private final OnTrayectoClickListener listener;

    public TrayectoAdapter(List<Trayecto> trayectos, OnTrayectoClickListener listener) {
        this.trayectos = trayectos;
        this.listener = listener;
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
        holder.bind(trayecto, listener);
    }

    @Override
    public int getItemCount() {
        return trayectos != null ? trayectos.size() : 0;
    }

    public static class TrayectoViewHolder extends RecyclerView.ViewHolder {

        private final TextView tvNombre;
        private final TextView tvDetalle;
        private final SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy • hh:mm a", new Locale("es", "MX"));

        public TrayectoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvDetalle = itemView.findViewById(R.id.tvDetalle);
        }

        public void bind(Trayecto trayecto, OnTrayectoClickListener listener) {
            tvNombre.setText(trayecto.getNombre() != null ? trayecto.getNombre() : "Sin nombre");

            Date fecha = trayecto.getFecha_creacion();
            String fechaTexto = (fecha != null) ? sdf.format(fecha) : "Sin fecha";
            tvDetalle.setText("Puntos: " + trayecto.getPuntos() + " • " + fechaTexto);

            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onTrayectoClick(trayecto);
                }
            });
        }
    }
}