import java.util.Scanner;

public class Ejercicio8 {
    static void main(String[] args) {
        double IVA=0.12;
        Scanner sc=new Scanner(System.in);
        System.out.printf("Ingresa el precio: ");
        Double precio =sc.nextDouble();
        Double PIVA= precio*IVA;
        Double Pfinal = precio+PIVA;
        System.out.printf("Precio Final: "+Pfinal);


    }
}
