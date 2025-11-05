package moviles.pablohiguero.recyclerviewfrutas;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

// 1. Importaciones correctas para Realm
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import io.realm.Realm;
import io.realm.RealmChangeListener;
import io.realm.RealmResults;

import moviles.pablohiguero.recyclerviewfrutas.adapters.ElementAdapter;
import moviles.pablohiguero.recyclerviewfrutas.model.Elementos;

public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerElement;
    private LinearLayout header;
    private boolean modo = false;
    private TextView text;
    private FloatingActionButton botonAnadir;
    // 2. Variables de Realm
    private Realm realm;
    // Esta será la lista "viva" que viene de la base de datos
    private RealmResults<Elementos> frutas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        // 3. Inicializar Realm
        realm = Realm.getDefaultInstance();
        realm.beginTransaction();
        realm.delete(Elementos.class);
        realm.commitTransaction();
        recyclerElement = findViewById(R.id.recyclerElement);
        header = findViewById(R.id.header);
        text = findViewById(R.id.textViewHeader);
        text.setText("Cambiar a lista");
        botonAnadir = findViewById(R.id.floatingActionButton);
        // 4. GUARDAR DATOS INICIALES
        // Se comprueba si la base de datos ya tiene datos para no duplicarlos.
        if (realm.where(Elementos.class).count() == 0) {
            guardarFrutasIniciales();
        }
        // 5. OBTENER DATOS DE REALM
        // Se leen todos los 'Elementos' de la base de datos.
        frutas = realm.where(Elementos.class).findAll();
        ElementAdapter.OnItemClickListener listener = s -> {
            Log.e("Prueba", "Clic en: " + s);
            Toast.makeText(this, "Fruta: " + s, Toast.LENGTH_SHORT).show();
        };
        ElementAdapter elementAdapter = new ElementAdapter(frutas, listener, modo);
        frutas.addChangeListener(new RealmChangeListener<RealmResults<Elementos>>() {
            @Override
            public void onChange(RealmResults<Elementos> frutas) {
                elementAdapter.notifyDataSetChanged();
            }
        });
        recyclerElement.setAdapter(elementAdapter);
        recyclerElement.setLayoutManager(new GridLayoutManager(this, 2));
        header.setOnClickListener(v -> {
            modo = !modo;
            ElementAdapter newElementAdapter = new ElementAdapter(frutas, listener, modo);
            recyclerElement.setAdapter(newElementAdapter);
            if (modo) {
                recyclerElement.setLayoutManager(new LinearLayoutManager(this));
                text.setText("Cambiar a cuadrícula");
            } else {
                recyclerElement.setLayoutManager(new GridLayoutManager(this, 2));
                text.setText("Cambiar a lista");
            }
        });
        botonAnadir.setOnClickListener(v -> {
        realm.beginTransaction();
        realm.copyToRealm(new Elementos("Kiwi2", R.drawable.kiwi));
        realm.commitTransaction();
        });
    }

    /* Guarda la lista inicial de frutas en Realm DENTRO DE UNA ÚNICA TRANSACCIÓN.
     */
    private void guardarFrutasIniciales() {
        // executeTransaction gestiona begin/commit/cancel
        // realm.executeTransaction(r -> { // 'r' es la instancia de Realm para la transacción
           // r.copyToRealm(new Elementos("Coco", R.drawable.coco));
            //r.copyToRealm(new Elementos("Kiwi", R.drawable.kiwi));
            //r.copyToRealm(new Elementos("Limón", R.drawable.limon));
            //r.copyToRealm(new Elementos("Manzana", R.drawable.manzana));
            //r.copyToRealm(new Elementos("Pera", R.drawable.pera));
            //r.copyToRealm(new Elementos("Plátano", R.drawable.platano));
            //r.copyToRealm(new Elementos("Uva", R.drawable.uva));
        //});
        /* Guarda la lista inicial de frutas en transacciones SEPARADAS (una por una).
         * NOTA: Esto es menos eficiente que usar executeTransaction una sola vez.
         */
            realm.beginTransaction();
            realm.copyToRealm(new Elementos("Coco", R.drawable.coco));
            realm.commitTransaction();

            realm.beginTransaction();
            realm.copyToRealm(new Elementos("Kiwi", R.drawable.kiwi));
            realm.commitTransaction();
            realm.beginTransaction();
            realm.copyToRealm(new Elementos("Limón", R.drawable.limon));
            realm.commitTransaction();
            realm.beginTransaction();
            realm.copyToRealm(new Elementos("Manzana", R.drawable.manzana));
            realm.commitTransaction();
            realm.beginTransaction();
            realm.copyToRealm(new Elementos("Pera", R.drawable.pera));
            realm.commitTransaction();
            realm.beginTransaction();
            realm.copyToRealm(new Elementos("Plátano", R.drawable.platano));
            realm.commitTransaction();
            realm.beginTransaction();
            realm.copyToRealm(new Elementos("Uva", R.drawable.uva));
            realm.commitTransaction();
        }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Cierra la instancia de Realm
        if (realm != null && !realm.isClosed()) {
            realm.close();
        }
    }
}
