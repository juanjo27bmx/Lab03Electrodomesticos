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
import android.view.View;
import android.widget.RadioButton;
import android.widget.Toast;

import unc.edu.pe.lab03electrodomesticos.databinding.DetalleProductoBinding;

public class DetalleProducto extends AppCompatActivity {

    DetalleProductoBinding binding;
    Producto producto;

    // Obsequio generado
    int imagenObsequio = 0;
    String nombreObsequio = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = DetalleProductoBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // -------------------------------------------------------
        // 1. Recibir producto desde MainActivity
        // -------------------------------------------------------
        producto = getIntent().getParcelableExtra("producto");
        int imagenProducto = getIntent().getIntExtra("imgProducto", 0);

        if (producto == null) {
            Toast.makeText(this, "No se pudo cargar el producto", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Mostrar datos
        binding.tvDetNombre.setText(producto.getNombre());
        binding.tvDetPrecio.setText("S/ " + producto.getPrecio());
        binding.imgProducto.setImageResource(imagenProducto);


        // Ocultar obsequio inicialmente
        binding.imgObsequio.setVisibility(View.GONE);
        binding.tvObsequio.setVisibility(View.GONE);


        // -------------------------------------------------------
        // 2. Generar Obsequio
        // -------------------------------------------------------
        binding.btnObsequio.setOnClickListener(v -> {
            vibrar();
            generarObsequio();
        });



        // -------------------------------------------------------
        // 3. Botón Comprar → Enviar a ResumenCompra
        // -------------------------------------------------------
        binding.btnComprar.setOnClickListener(v -> {
            vibrar();
            enviarResumen();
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

    // ============================================
    //   GENERAR OBSEQUIO
    // ============================================
    private void generarObsequio() {

        int random = (int) (Math.random() * 3); // 0,1,2

        switch (random) {
            case 0:
                imagenObsequio = R.drawable.obsequio1;
                nombreObsequio = "Licuadora Mini";
                break;

            case 1:
                imagenObsequio = R.drawable.obsequio2;
                nombreObsequio = "Tostadora Eléctrica";
                break;

            case 2:
                imagenObsequio = R.drawable.obsequio3;
                nombreObsequio = "Juego de Vajilla";
                break;
        }

        binding.imgObsequio.setImageResource(imagenObsequio);
        binding.imgObsequio.setVisibility(View.VISIBLE);

        binding.tvObsequio.setText(nombreObsequio);
        binding.tvObsequio.setVisibility(View.VISIBLE);
    }

    //   ENVIAR RESUMEN
    private void enviarResumen() {

        if (binding.etCantidad.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "Ingrese cantidad válida", Toast.LENGTH_SHORT).show();
            return;
        }

        int cantidad = Integer.parseInt(binding.etCantidad.getText().toString().trim());
        double precioUnit = producto.getPrecio();

        // ---- Adicionales ----
        double adicionales = 0;
        String adicionalesTxt = "";

        if (binding.chkGarantia.isChecked()) {
            adicionales += 30;
            adicionalesTxt += "- Garantía extendida (S/ 30)\n";
        }
        if (binding.chkDelivery.isChecked()) {
            adicionales += 10;
            adicionalesTxt += "- Delivery (S/ 10)\n";
        }
        if (adicionalesTxt.equals("")) adicionalesTxt = "- Ninguno";

        // ---- Descuento ----
        double descuentoPorc = 0;
        int selectedId = binding.rgDescuento.getCheckedRadioButtonId();

        if (selectedId == binding.rb5.getId()) descuentoPorc = 5;
        if (selectedId == binding.rb10.getId()) descuentoPorc = 10;

        // ---- Cálculo ----
        double subtotal = precioUnit * cantidad + adicionales;
        double descuentoMonto = subtotal * (descuentoPorc / 100);
        double totalFinal = subtotal - descuentoMonto;

        // ---- Enviar datos ----
        Intent intent = new Intent(DetalleProducto.this, ResumenCompra.class);

        intent.putExtra("nombre", producto.getNombre());
        intent.putExtra("precio", precioUnit);
        intent.putExtra("cantidad", cantidad);
        intent.putExtra("adicionalesTxt", adicionalesTxt);
        intent.putExtra("descuentoPorc", descuentoPorc);
        intent.putExtra("total", totalFinal);

        intent.putExtra("obsequioImg", imagenObsequio);
        intent.putExtra("obsequioTxt", nombreObsequio);

        startActivity(intent);
    }

}
