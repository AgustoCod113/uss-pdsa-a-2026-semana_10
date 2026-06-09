package strategy;

public class DescuentoVIP implements EstrategiaDescuento {

    @Override
    public double calcularDescuento(double montoBase) {
        return montoBase * 0.15;
    }

}