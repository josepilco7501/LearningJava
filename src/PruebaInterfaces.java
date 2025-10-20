public class PruebaInterfaces {

    public static void main(String[] args) {
        CalculadoraAvanzada calc = new CalculadoraSimple();

        System.out.println("Suma: " + calc.sumar(5, 3));
        System.out.println("Resta: " + calc.restar(10, 4));

        // Llamando al método estático directamente desde la interfaz
        System.out.println("Multiplicación: " + CalculadoraAvanzada.multiplicar(6, 7));
    }

}

class CalculadoraSimple implements CalculadoraAvanzada {

    @Override
    public double sumar(double a, double b) {
        return a + b;
    }

    // Opcionalmente, puedes sobrescribir el método default
    @Override
    public double restar(double a, double b) {
        System.out.println("Método restar sobrescrito en la clase.");
        return a - b;
    }
}

