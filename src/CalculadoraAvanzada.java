public interface CalculadoraAvanzada {

    // 🔹 1. Método ABSTRACTO (por defecto: public y abstract)
    // Debe ser implementado por cualquier clase que use esta interfaz
    double sumar(double a, double b);

    // 🔹 2. Método DEFAULT (tiene implementación por defecto)
    // Las clases pueden usarlo directamente o sobrescribirlo
    default double restar(double a, double b) {
        registrarOperacion("restar", a, b);
        return a - b;
    }

    // 🔹 3. Método STATIC (pertenece a la interfaz, no a las clases)
    // Se invoca directamente usando el nombre de la interfaz
    static double multiplicar(double a, double b) {
        return a * b;
    }

    // 🔹 4. Método PRIVATE (desde Java 9)
    // Solo se usa dentro de la propia interfaz para reutilizar código
    private void registrarOperacion(String operacion, double a, double b) {
        System.out.println("Ejecutando operación: " + operacion +
                " con valores " + a + " y " + b);
    }
}
