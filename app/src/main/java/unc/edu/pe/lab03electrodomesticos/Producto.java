package unc.edu.pe.lab03electrodomesticos;

import android.os.Parcel;
import android.os.Parcelable;

public class Producto implements Parcelable {

    private String nombre;
    private double precio;
    private String descripcion;
    private int imagen; // <- ID del drawable

    public Producto(String nombre, double precio, String descripcion, int imagen) {
        this.nombre = nombre;
        this.precio = precio;
        this.descripcion = descripcion;
        this.imagen = imagen;
    }

    protected Producto(Parcel in) {
        nombre = in.readString();
        precio = in.readDouble();
        descripcion = in.readString();
        imagen = in.readInt();
    }

    public static final Creator<Producto> CREATOR = new Creator<Producto>() {
        @Override
        public Producto createFromParcel(Parcel in) {
            return new Producto(in);
        }

        @Override
        public Producto[] newArray(int size) {
            return new Producto[size];
        }
    };

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(nombre);
        dest.writeDouble(precio);
        dest.writeString(descripcion);
        dest.writeInt(imagen);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getImagen() {
        return imagen;
    }
}
