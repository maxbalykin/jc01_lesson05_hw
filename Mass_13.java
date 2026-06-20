import java.util.Random;

public class Mass_13 {
    public static void main(String[] args) {
        Random rand = new Random();
        int n = 15;
        int[] mas = new int[n];
        int M = 5;
        int L = 10;
        int N = 50;
        int count = 0;

        for (int i = 0; i < mas.length; i++) {
            mas[i] = rand.nextInt(100) + 1;
            System.out.print(mas[i] + " ");
        }

        System.out.println("\n\nИщем числа кратные " + M + " от " + L + " до " + N + ":");

        for (int i = 0; i < mas.length; i++) {
            if (mas[i] % M == 0 && mas[i] >= L && mas[i] <= N) {
                System.out.print(mas[i] + " ");
                count++;
            }
        }

        System.out.println("\n\nКоличество элементов: " + count);
    }
}