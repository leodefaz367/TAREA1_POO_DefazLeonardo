import java.util.Scanner;

public class Ejercicio12 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.printf("Ingresa tu edad: ");
        int edad= sc.nextInt();
        if (edad>=18){
            System.out.printf("MAYOR DE EDAD");
        }
        else {
            System.out.printf("MENOR DE EDAD");
        }
    }
}
