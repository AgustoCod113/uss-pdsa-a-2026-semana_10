package strategy;

public class DescuentoPromocion implements EstrategiaDescuento {

    @Override
    public double calcularDescuento(double montoBase) {
        return 20.0;
    }

}