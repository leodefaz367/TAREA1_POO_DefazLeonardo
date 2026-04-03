import java.util.Scanner;

public class Ejercicio14 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingresa un numero: ");
        int n= sc.nextInt();
        for (int i = 0 ; i <=12 ; i++){
            System.out.printf("%d * %d = %d\n",n ,i ,n*i);
        }
    }
}
