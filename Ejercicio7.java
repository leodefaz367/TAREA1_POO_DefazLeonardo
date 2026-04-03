import java.util.Scanner;

public class Ejercicio7 {
    static void main(String[] args) {
        String curso = "Java";
        Scanner sc = new Scanner(System.in);
        System.out.printf("Ingrese su nombre: ");
        String nombre = sc.nextLine();
        System.out.printf("Bienvenido "+ nombre + " al curso de " +curso);
    }
}
