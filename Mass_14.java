import java.util.Random;

public class Mass_14 {
    public static void main(String[] args) {
        Random rand = new Random();
        int n = 10;
        int[] mas = new int[n];

        for (int i = 0; i < mas.length; i++) {
            mas[i] = rand.nextInt(20) - 10;
            System.out.print(mas[i] + " ");
        }

        int maxEven = mas[0];
        int minOdd = mas[0];
        boolean hasEven = false;
        boolean hasOdd = false;

        for (int i = 0; i < mas.length; i++) {
            if (i % 2 == 0) {
                if (!hasEven) {
                    maxEven = mas[i];
                    hasEven = true;
                } else if (mas[i] > maxEven) {
                    maxEven = mas[i];
                }
            } else {
                if (!hasOdd) {
                    minOdd = mas[i];
                    hasOdd = true;
                } else if (mas[i] < minOdd) {
                    minOdd = mas[i];
                }
            }
        }

        System.out.println("\nМаксимум среди элементов с четными индексами (a0, a2, a4, ...): " + maxEven);
        System.out.println("Минимум среди элементов с нечетными индексами (a1, a3, a5, ...): " + minOdd);
    }
}