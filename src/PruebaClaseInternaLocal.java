public class PruebaClaseInternaLocal {
    public Runnable crearSaludo(String nombre) {

        class Interna implements Runnable {
            public void run() {
                System.out.println("Hola " + nombre);
            }
        }

        return new Interna();
    }

    public static void main(String[] args) {
        Runnable r = new PruebaClaseInternaLocal().crearSaludo("Ana");
        r.run(); // <- Aquí se ejecuta después de que el método terminó
    }
}
