package co.edu.unipiloto.listviews;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ListView listViewMain;
    private String[] opciones = {"Encomiendas", "Usuarios", "Reportes"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listViewMain = findViewById(R.id.listViewMain);

        // Adaptador simple con las opciones del menú
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                opciones
        );
        listViewMain.setAdapter(adapter);

        // Manejar clic en un ítem
        listViewMain.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                // Enviar el nombre de la opción seleccionada a CategoryActivity
                Intent intent = new Intent(MainActivity.this, CategoryActivity.class);
                intent.putExtra("categoria", opciones[position]);
                startActivity(intent);
            }
        });
    }
}
