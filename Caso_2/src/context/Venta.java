package context;

import strategy.EstrategiaDescuento;

public class Venta {

    private double monto;
    private EstrategiaDescuento estrategia;

    public Venta(double monto, EstrategiaDescuento estrategia) {
        this.monto = monto;
        this.estrategia = estrategia;
    }

    public void setStrategy(EstrategiaDescuento estrategia) {
        this.estrategia = estrategia;
    }

    public String calcularTotal() {

        double descuento = estrategia.calcularDescuento(monto);
        double total = monto - descuento;

        return String.format(
                "Subtotal: S/%.2f | Descuento: S/%.2f | Total: S/%.2f",
                monto,
                descuento,
                total
        );
    }
}