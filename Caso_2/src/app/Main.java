package app;

import context.Venta;
import strategy.DescuentoPromocion;
import strategy.DescuentoRegular;
import strategy.DescuentoVIP;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== VENTA 1 - CLIENTE REGULAR ===");

        Venta venta1 = new Venta(
                200,
                new DescuentoRegular()
        );

        System.out.println(venta1.calcularTotal());



        System.out.println("\n=== VENTA 2 - CLIENTE VIP ===");

        Venta venta2 = new Venta(
                200,
                new DescuentoVIP()
        );

        System.out.println(venta2.calcularTotal());



        System.out.println("\n=== VENTA 3 - PROMOCIÓN ===");

        Venta venta3 = new Venta(
                200,
                new DescuentoPromocion()
        );

        System.out.println(venta3.calcularTotal());



        System.out.println("\n=== VENTA 4 - CAMBIO DINÁMICO DE ESTRATEGIA ===");

        Venta venta4 = new Venta(
                300,
                new DescuentoRegular()
        );

        System.out.println("Regular:");
        System.out.println(venta4.calcularTotal());



        venta4.setStrategy(new DescuentoVIP());

        System.out.println("VIP:");
        System.out.println(venta4.calcularTotal());



        venta4.setStrategy(new DescuentoPromocion());

        System.out.println("Promoción:");
        System.out.println(venta4.calcularTotal());
    }
}