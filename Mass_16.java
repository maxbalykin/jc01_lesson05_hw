import java.util.Random;

public class Mass_16 {
    public static void main(String[] args) {
        Random rand = new Random();
        int n = 5;
        int size = 2 * n;
        double[] mas = new double[size];

        for (int i = 0; i < mas.length; i++) {
            mas[i] = Math.round((rand.nextDouble() * 20 - 10) * 100) / 100.0;
            System.out.print(mas[i] + " ");
        }

        double maxSum = mas[0] + mas[size - 1];

        for (int i = 0; i < n; i++) {
            double sum = mas[i] + mas[size - 1 - i];
            if (sum > maxSum) {
                maxSum = sum;
            }
        }

        System.out.println("\n\nМаксимальная сумма: " + maxSum);
    }
}