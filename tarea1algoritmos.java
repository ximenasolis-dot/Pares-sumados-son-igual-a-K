public class Main {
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

        boolean encontrado = false;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (suma(arr, i, j) == K) {
                    encontrado = true;
                    break;
                }
            }
            if (encontrado) break;
        }

        if (encontrado) {
            System.out.println("Sí existe un par cuya suma es " + K);
        } else {
            System.out.println("No existe ningún par cuya suma sea " + K);
        }

        scanner.close();
    }

    public static int suma(int[] arr, int x, int y) {
        return arr[x] + arr[y];
    }
}
