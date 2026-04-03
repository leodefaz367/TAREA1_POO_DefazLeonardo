import java.util.Scanner;

public class Ejercicio6 {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.printf("Ingrese un precio: ");
        float p = sc.nextFloat();
        System.out.printf("Ingrese la cantidad: ");
        int c= sc.nextInt();
        float total = c*p;
        System.out.printf("Total a pagar: " + total);
    }
}
