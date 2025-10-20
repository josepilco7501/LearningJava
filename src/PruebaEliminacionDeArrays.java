import java.util.Arrays;

public class PruebaEliminacionDeArrays {

    public static void main(String[] args) {
        int[] enteros = new int[5];
        enteros[0] = 1;
        enteros[1] = 2;
        enteros[2] = 3;
        enteros[3] = 4;
        enteros[4] = 5;

        System.out.println(Arrays.toString(enteros));

        for (int i = 2; i < enteros.length -1; i++) {
            enteros[i] = enteros[i + 1];
        }

        System.out.println(Arrays.toString(enteros));
    }


}