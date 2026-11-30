package mx.edu.uth.gps_360;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import mx.edu.uth.gps_360.dto.UsuarioResponse;
import mx.edu.uth.gps_360.ws.WebApiAdapter;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private Button btnIngresar;
    private EditText edtUsuario;
    private EditText edtPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtUsuario = findViewById(R.id.edtUsuario);
        edtPassword = findViewById(R.id.edtPassword);
        btnIngresar = findViewById(R.id.btnIngresar);

        btnIngresar.setOnClickListener(v -> {

            String usuario = edtUsuario.getText().toString().trim();

            String password = edtPassword.getText().toString().trim();

            if (usuario.isEmpty()) {
                edtUsuario.setError("Ingrese el usuario");
                edtUsuario.requestFocus();
                return;
            }

            if (password.isEmpty()) {
                edtPassword.setError("Ingrese la contraseña");
                edtPassword.requestFocus();
                return;
            }

            WebApiAdapter.getApiService().validaAcceso(usuario, password).enqueue(new Callback<UsuarioResponse>() {

                @Override
                public void onResponse(
                        Call<UsuarioResponse> call,
                        Response<UsuarioResponse> response) {

                    if (response.isSuccessful() && response.body() != null) {

                        UsuarioResponse acceso = response.body();

                        if (acceso.isAcceso()) {

                            Toast.makeText(MainActivity.this, "Bienvenido " + usuario, Toast.LENGTH_SHORT).show();

                            Intent intent = new Intent(MainActivity.this, MenuActivity.class);

                            startActivity(intent);
                            finish();

                        } else {

                            Toast.makeText(MainActivity.this, "Usuario o contraseña incorrectos", Toast.LENGTH_LONG).show();

                            edtPassword.setText("");
                            edtPassword.requestFocus();
                        }

                    } else {

                        Toast.makeText(MainActivity.this, "Usuario o contraseña incorrectos", Toast.LENGTH_LONG).show();
                    }
                }

                @Override
                public void onFailure(Call<UsuarioResponse> call, Throwable t) {

                    Toast.makeText(MainActivity.this, "Error de conexión con el servidor", Toast.LENGTH_LONG).show();
                }
            });
        });
    }
}