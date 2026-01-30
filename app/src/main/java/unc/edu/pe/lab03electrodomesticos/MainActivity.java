package unc.edu.pe.lab03electrodomesticos;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.content.Intent;
import android.os.Bundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.widget.ArrayAdapter;

import java.util.ArrayList;

import unc.edu.pe.lab03electrodomesticos.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;
    ArrayList<Producto> listaProductos = new ArrayList<>();
    ArrayList<String> nombresProductos = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1) Cargar productos
        cargarProductos();

        // 2) Mostrar nombres en el ListView
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                nombresProductos
        );

        binding.lvProductos.setAdapter(adapter);

        // 3) Evento al seleccionar un producto
        binding.lvProductos.setOnItemClickListener((parent, view, position, id) -> {
            vibrar();
            Producto seleccionado = listaProductos.get(position);

            Intent intent = new Intent(MainActivity.this, DetalleProducto.class);

            // Enviamos el producto completo
            intent.putExtra("producto", seleccionado);

            // Enviar imagen (ID del drawable)
            intent.putExtra("imgProducto", seleccionado.getImagen());

            startActivity(intent);
        });
    }

    //Metodo para la vibracion:
    private void vibrar() {
        Vibrator vibrator = (Vibrator) getSystemService(VIBRATOR_SERVICE);

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            vibrator.vibrate(VibrationEffect.createOneShot(80, VibrationEffect.DEFAULT_AMPLITUDE));
        } else {
            vibrator.vibrate(80);
        }
    }


    private void cargarProductos() {

        // Agregar varios productos con imagen
        listaProductos.add(new Producto(
                "Refrigeradora LG 374L",
                1499.90,
                "Refrigeradora de alta eficiencia energética",
                R.drawable.refri
        ));

        listaProductos.add(new Producto(
                "Lavadora Samsung 16Kg",
                1299.00,
                "Lavadora automática con múltiples programas",
                R.drawable.lavadora
        ));

        listaProductos.add(new Producto(
                "Cocina Mabe 5 hornillas",
                999.00,
                "Cocina a gas de acero inoxidable",
                R.drawable.cocina
        ));

        listaProductos.add(new Producto(
                "Microondas Panasonic 32L",
                399.00,
                "Microondas con 10 niveles de potencia",
                R.drawable.microondas
        ));

        listaProductos.add(new Producto(
                "Smart TV LG 55'' 4K",
                1899.00,
                "Televisor UHD con IA integrada",
                R.drawable.tv
        ));

        // Llenar lista visible de nombres
        for (Producto p : listaProductos) {
            nombresProductos.add(p.getNombre());
        }
    }
}
