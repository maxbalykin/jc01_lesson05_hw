import java.util.Random;

public class Mass_15 {
    public static void main(String[] args) {
        Random rand = new Random();
        int n = 10;
        double[] mas = new double[n];
        double c = -5.0;
        double d = 5.0;

        for (int i = 0; i < mas.length; i++) {
            mas[i] = Math.round((rand.nextDouble() * 20 - 10) * 100) / 100.0;
            System.out.print(mas[i] + " ");
        }

        System.out.println("\n\nЭлементы принадлежащие отрезку [" + c + ", " + d + "]:");

        for (int i = 0; i < mas.length; i++) {
            if (mas[i] >= c && mas[i] <= d) {
                System.out.print(mas[i] + " ");
            }
        }
    }
}