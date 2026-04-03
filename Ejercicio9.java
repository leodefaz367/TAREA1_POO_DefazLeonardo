import java.util.Scanner;

public class Ejercicio9 {
    static void main(String[] args) {
        Double bono =0.10;
        Scanner sc= new Scanner(System.in);
        System.out.printf("Ingresa tu sueldo: ");
        Double sueldo = sc.nextDouble();
        Double SBono = sueldo*bono;
        Double Stotal= SBono+sueldo;
        System.out.printf("Sueldo final: "+Stotal);
    }
}
