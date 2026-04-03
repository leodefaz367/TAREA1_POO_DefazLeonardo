import java.util.Scanner;

public class Ejercicio10 {
    static void main() {
        Scanner sc= new Scanner(System.in);
        System.out.printf("Ingrese un numero: ");
        int n = sc.nextInt();
        if (n>0){
            System.out.printf("Positivo");
        }
        else {
            System.out.printf("Negativo");
        }

    }
}
