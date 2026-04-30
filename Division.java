public class Division {
    public double ejecutar(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Error: No se puede dividir entre cero");
        }
        return a / b;
    }
}
