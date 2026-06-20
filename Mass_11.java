import java.util.Random;

public class Mass_11 {

    public static void main(String[] args) {
        Random rand = new Random();
        int n = 10;
        int[] mas = new int[n];
        int M = 7;
        int L = 3;

        for (int i = 0; i < mas.length; i++) {
            mas[i] = rand.nextInt(100) + 1;
            System.out.print(mas[i] + " ");
        }

        System.out.println("\n\nЧисла, у которых остаток от деления на " + M + " равен " + L + ":");

        for (int i = 0; i < mas.length; i++) {
            if (mas[i] % M == L) {
                System.out.print(mas[i] + " ");
            }
        }
    }
}