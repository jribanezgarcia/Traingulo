import java.util.Scanner;

/**
 *@author Juan Rafael Ibañez Garcia
* @version 1.1.1.0
 * */
public class Triangulo {

    private static Scanner teclado;

    /**
     * Punto de entrada del programa.
     * @param args argumenos de linea de comandos no se utilizan
     */
    public static void main(String[] args) {

        double l1, l2, l3;
        teclado = new Scanner(System.in);

        System.out.println("Introduce el primer lado del triángulo:");
        l1 = teclado.nextDouble();
        System.out.println("Introduce el segundo lado del triángulo:");
        l2 = teclado.nextInt();
        System.out.println("Introduce el tercer lado del triángulo:");
        l3 = teclado.nextFloat();

        try {
            String resultado = tipoTriangulo(l1, l2, l3);
            System.out.println(resultado);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        teclado.close();
    }

    /**
     * @param l1 longitud de primer lado triangulo
     * @param l2 longitud segundo lado triangulo
     * @param l3 longitud tercer lado triangulo
     * @return devuelve una cadena de texto con el perimetro
     * @throws IllegalArgumentException si los lados son menor que 0
     */
    public static String tipoTriangulo(double l1, double l2, double l3) {

        if (l1 <= 0 || l2 <= 0 || l3 <= 0) {
            throw new IllegalArgumentException("Los lados del triángulo deben ser mayores que cero.");
        }

        String t = "";

        if (l1 == l2 && l2 == l3) {
            t = "equilátero";
        } else if (l1 == l2 || l1 == l3 || l2 == l3) {
            t = "isósceles";
        } else {
            t = "escaleno";
        }
        double perimetro = l1 + l2 + l3;
        return "El triángulo es " + t + " y su perímetro es: " + perimetro;
    }
}