import java.util.Random;

public class Mass_09 {

    public static void main(String[] args) {
        Random rand = new Random();
        int n = 10;
        int[] mas = new int[n];
        int max, min;
        int maxi, mini;


        for (int i = 0; i < mas.length; i++) {
            mas[i] = rand.nextInt(20) - 10;

            System.out.print(mas[i] + " ");

        }
        max = mas[0];
        maxi = 0;
        for (int i = 0; i < mas.length; i++) {
            if (mas[i] > max) {
                max = mas[i];
                maxi = i;
            }
        }
        System.out.println("\nМакс число " + max + " индекс " + maxi);

        min = mas[0];
        mini = 0;
        for (int i = 0; i < mas.length; i++) {
            if (mas[i] < min) {
                min = mas[i];
                mini = i;
            }
        }
        System.out.println("\nМин число " + min + " индекс " + mini);

        mas[maxi] = min;
        mas[mini] = max;

        for (int i = 0; i < mas.length; i++) {
            System.out.print(mas[i] + " ");


        }
    }
}