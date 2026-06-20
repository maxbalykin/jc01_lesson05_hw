import java.util.Random;

public class Mass_17 {
    public static void main(String[] args) {
        Random rand = new Random();
        int n = 10;
        int[] mas = new int[n];
        int min = 0;
        int count = 0;

        for (int i = 0; i < mas.length; i++) {
            mas[i] = rand.nextInt(20) - 10;
            System.out.print(mas[i] + " ");
        }

        min = mas[0];
        for (int i = 1; i < mas.length; i++) {
            if (mas[i] < min) {
                min = mas[i];
            }
        }

        for (int i = 0; i < mas.length; i++) {
            if (mas[i] == min) {
                count++;
            }
        }

        int[] newMas = new int[n - count];
        int index = 0;

        for (int i = 0; i < mas.length; i++) {
            if (mas[i] != min) {
                newMas[index] = mas[i];
                index++;
            }
        }

        System.out.println("\nМинимальный элемент: " + min);
        System.out.print("Новая последовательность: ");
        for (int i = 0; i < newMas.length; i++) {
            System.out.print(newMas[i] + " ");
        }
    }
}