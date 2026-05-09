
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float[][] matriz = new float[12][12];
        char o = sc.next().charAt(0);
        float soma = 0;

        for (int i = 0; i < 12; i++) {
            for (int j = 0; j < 12; j++) {
                matriz[i][j] = sc.nextFloat();
            }
        }

        for (int i = 1; i < 12; i++) {
            for (int j = 11; j > (11 - i); j--) {
                soma += matriz[i][j];
            }
        }

        if (o == 'S') {
            System.out.printf("%.1f%n", soma);
        } else if (o == 'M') {
            float media = soma / 66;
            System.out.printf("%.1f%n", media);
        }
    }
}
