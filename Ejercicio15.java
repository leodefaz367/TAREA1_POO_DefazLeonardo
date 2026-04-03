import java.util.Scanner;

public class Ejercicio15 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.printf("Ingresa un numero: ");
        int n= sc.nextInt();
        int suma = 0;
        for (int i =0; i<=n ; i++){
            System.out.println(suma+=i);
        }
    }
}
