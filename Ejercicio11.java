import java.util.Scanner;

public class Ejercicio11 {
    static void main() {
        Scanner sc= new Scanner(System.in);
        System.out.printf("Imngresa la nota: ");
        float nota = sc.nextFloat();
        if (nota>=7){
            System.out.printf("APROBADO");
        }
        else {
            System.out.printf("REPROBADO");
        }
    }
}
