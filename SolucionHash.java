import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class SolucionHash {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Tamaño del arreglo: ");
        int n = scanner.nextInt();

        int[] arr = new int[n];
        System.out.println("Ingresa " + n + " números:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        System.out.print("Valor de K: ");
        int K = scanner.nextInt();

        Set<Integer> diccionario = new HashSet<>();
        boolean encontrado = false;

        for (int elemento : arr) {
            int complemento = K - elemento;
            if (diccionario.contains(complemento)) {
                System.out.println("Sí existe un par cuya suma es " + K);
                encontrado = true;
                break;
            }
            diccionario.add(elemento);
        }

        if (!encontrado) {
            System.out.println("No existe ningún par cuya suma sea " + K);
        }

        scanner.close();
    }
}