import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        ArrayList<Integer> fibonacci = new ArrayList<>();

        System.out.print("Ingresa la cantidad de números: ");
        int num = leer.nextInt();
        fibonacci.add(0);
        fibonacci.add(1);

        for (int i = 2; i < num; i++) {
            int numSiguiente = fibonacci.get(i - 1) + fibonacci.get(i - 2);
            fibonacci.add(numSiguiente);
        }
        
        System.out.println(fibonacci);
        System.out.println("El índice 5 es: " + fibonacci.get(5));
    }
}