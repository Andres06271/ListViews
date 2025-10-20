package co.edu.unipiloto.listviews;

import android.content.Intent;
import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class CategoryActivity extends AppCompatActivity {

    private TextView tvCategoria;
    private ListView listViewCategory;
    private String categoriaSeleccionada;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);

        tvCategoria = findViewById(R.id.tvCategoria);
        listViewCategory = findViewById(R.id.listViewCategory);

        // Obtener la categoría seleccionada desde MainActivity
        categoriaSeleccionada = getIntent().getStringExtra("categoria");
        tvCategoria.setText(categoriaSeleccionada);

        // Simulamos una lista de elementos dependiendo de la categoría
        String[] elementos;
        switch (categoriaSeleccionada) {
            case "Encomiendas":
                elementos = new String[]{"Paquete 001", "Paquete 002", "Caja 003"};
                break;
            case "Usuarios":
                elementos = new String[]{"Juan Pérez", "Ana Torres", "Carlos Gómez"};
                break;
            case "Reportes":
                elementos = new String[]{"Mensual Enero", "Mensual Febrero", "Anual 2025"};
                break;
            default:
                elementos = new String[]{"Sin elementos"};
                break;
        }

        // Adaptador para mostrar la lista
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                elementos
        );
        listViewCategory.setAdapter(adapter);

        // Cuando se toca un elemento, se abre el detalle
        listViewCategory.setOnItemClickListener((AdapterView<?> parent, android.view.View view, int position, long id) -> {
            Intent intent = new Intent(CategoryActivity.this, DetailActivity.class);
            intent.putExtra("categoria", categoriaSeleccionada);
            intent.putExtra("elemento", elementos[position]);
            startActivity(intent);
        });
    }
}
