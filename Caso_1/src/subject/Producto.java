package subject;

import java.util.ArrayList;
import java.util.List;

import observer.Observador;

public class Producto {

    private String nombre;
    private double precio;

    private List<Observador> observadores;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
        this.observadores = new ArrayList<>();
    }

    // Registrar observer
    public void registrarObservador(Observador o) {
        observadores.add(o);
    }

    // Eliminar observer
    public void eliminarObservador(Observador o) {
        observadores.remove(o);
    }

    // Notificar observers
    private void notificarObservadores(double precioAnterior,
            double precioNuevo) {

        for (Observador o : observadores) {
            o.actualizar(nombre, precioAnterior, precioNuevo);
        }
    }

    public void setPrecio(double nuevoPrecio) {

        double precioAnterior = this.precio;
        this.precio = nuevoPrecio;

        System.out.println("\n================================");
        System.out.println("Cambio de precio detectado");
        System.out.println("Producto: " + nombre);
        System.out.println("Antes: S/" + precioAnterior);
        System.out.println("Ahora : S/" + nuevoPrecio);
        System.out.println("================================");

        notificarObservadores(precioAnterior, nuevoPrecio);
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }
}
