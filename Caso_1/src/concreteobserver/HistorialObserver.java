package concreteobserver;

import observer.Observador;

public class HistorialObserver implements Observador {

    @Override
    public void actualizar(String producto,
                           double precioAnterior,
                           double precioNuevo) {

        System.out.println(
            "[HISTORIAL] Producto: " +
            producto +
            " | Antes: S/" +
            precioAnterior +
            " | Ahora: S/" +
            precioNuevo
        );
    }
}