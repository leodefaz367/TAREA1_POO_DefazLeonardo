import java.util.Scanner;

public class Ejercicio5 {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.printf("Ingresa un numero: ");
        int n=sc.nextInt();
        System.out.printf("Ingrees otro numero: ");
        int n1= sc.nextInt();
        System.out.printf("Resta: %d \nDivision %d", n-n1,n/n1);
    }
}
