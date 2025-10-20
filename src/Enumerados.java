import java.util.Scanner;

public class Enumerados {

    /**
     * Los tipos enumerados nos permite gu
     */

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Escribe una talla: MINI, MEDIANO, GRANDE , MUY_GRANDE");

        String entrada_talla = entrada.next().toUpperCase();

        Uso_Tallas_Enumerados la_talla  = Enum.valueOf(Uso_Tallas_Enumerados.class, entrada_talla );// Devuelve la constante de la clase enum especificada con el nombre especificado, en este caso el nombre que el usuario ingrese por consola
        System.out.println("Talla = " + la_talla);
        System.out.println("Abreviatura = " + la_talla.dameAbreviatura());


    }
}
