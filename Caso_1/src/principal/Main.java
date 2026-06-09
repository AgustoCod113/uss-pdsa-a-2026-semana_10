package principal;

import concreteobserver.ClienteObserver;
import concreteobserver.HistorialObserver;
import concreteobserver.MarketingObserver;
import subject.Producto;

public class Main {

    public static void main(String[] args) {

        Producto laptop =
                new Producto("Laptop Gamer", 5000);

        // Clientes
        ClienteObserver cliente1 =
                new ClienteObserver("Felix");

        ClienteObserver cliente2 =
                new ClienteObserver("Maria");

        // Historial
        HistorialObserver historial =
                new HistorialObserver();

        // Marketing
        MarketingObserver marketing =
                new MarketingObserver();

        // Registro de observers
        laptop.registrarObservador(cliente1);
        laptop.registrarObservador(cliente2);
        laptop.registrarObservador(historial);
        laptop.registrarObservador(marketing);

        // Cambio normal
        laptop.setPrecio(5200);

        // Baja menor al 20%
        laptop.setPrecio(4700);

        // Baja mayor al 20%
        laptop.setPrecio(3500);
    }
}