package co.edu.unipiloto.listviews;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    private TextView tvTituloDetalle, tvCategoriaDetalle, tvElementoDetalle, tvDescripcion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        tvTituloDetalle = findViewById(R.id.tvTituloDetalle);
        tvCategoriaDetalle = findViewById(R.id.tvCategoriaDetalle);
        tvElementoDetalle = findViewById(R.id.tvElementoDetalle);
        tvDescripcion = findViewById(R.id.tvDescripcion);

        // Recibir los datos enviados desde CategoryActivity
        String categoria = getIntent().getStringExtra("categoria");
        String elemento = getIntent().getStringExtra("elemento");

        tvCategoriaDetalle.setText("Categoría: " + categoria);
        tvElementoDetalle.setText("Elemento: " + elemento);

        // Simulación de descripción según categoría
        String descripcion;
        switch (categoria) {
            case "Encomiendas":
                descripcion = "Información detallada de la encomienda seleccionada.";
                break;
            case "Usuarios":
                descripcion = "Datos del usuario, roles y estado dentro de la plataforma.";
                break;
            case "Reportes":
                descripcion = "Detalles del reporte generado en el sistema.";
                break;
            default:
                descripcion = "Sin información disponible.";
                break;
        }

        tvDescripcion.setText(descripcion);
    }
}
