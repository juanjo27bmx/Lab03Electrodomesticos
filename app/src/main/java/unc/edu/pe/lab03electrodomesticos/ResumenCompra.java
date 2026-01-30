package unc.edu.pe.lab03electrodomesticos;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;

import unc.edu.pe.lab03electrodomesticos.databinding.ResumeCompraBinding;

public class ResumenCompra extends AppCompatActivity {

    ResumeCompraBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ResumeCompraBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        //Recibir datos enviados desde DetalleProducto
        String nombre = getIntent().getStringExtra("nombre");
        double precio = getIntent().getDoubleExtra("precio", 0);
        int cantidad = getIntent().getIntExtra("cantidad", 1);

        String adicionales = getIntent().getStringExtra("adicionalesTxt");
        double descuento = getIntent().getDoubleExtra("descuentoPorc", 0);

        double total = getIntent().getDoubleExtra("total", 0);

        int obsequioImagen = getIntent().getIntExtra("obsequioImg", 0);
        String obsequioTxt = getIntent().getStringExtra("obsequioTxt");

        // Mostrar información en pantalla

        // Nombre, precio y cantidad
        binding.tvResNombre.setText(nombre);
        binding.tvResPrecio.setText("Precio: S/ " + precio);
        binding.tvResCantidad.setText("Cantidad: " + cantidad);

        // Adicionales
        binding.tvResAdicionalesDetalle.setText(adicionales);

        // Descuento
        binding.tvResDescuentoValor.setText((int) descuento + "%");

        // OBSEQUIO
        if (obsequioImagen == 0) {
            // No hay obsequio → ocultar elementos
            binding.tvResObsequioTitulo.setVisibility(View.GONE);
            binding.imgResObsequio.setVisibility(View.GONE);
            binding.tvResObsequio.setVisibility(View.GONE);
        } else {
            // Hay obsequio → mostrar todo
            binding.tvResObsequioTitulo.setVisibility(View.VISIBLE);
            binding.imgResObsequio.setVisibility(View.VISIBLE);
            binding.tvResObsequio.setVisibility(View.VISIBLE);

            binding.imgResObsequio.setImageResource(obsequioImagen);
            binding.tvResObsequio.setText(obsequioTxt);
        }

        // TOTAL
        binding.tvResTotal.setText("Total a pagar: S/ " + String.format("%.2f", total));

        // Botón Finalizar
        binding.btnFinalizar.setOnClickListener(v -> {
            vibrar();
            Intent intent = new Intent(ResumenCompra.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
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
}
