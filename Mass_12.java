import java.util.Random;

public class Mass_12 {
    public static void main(String[] args) {
        Random rand = new Random();
        int n = 10;
        double[] mas = new double[n];
        double sum = 0;


        System.out.print("Массив: ");
        for (int i = 0; i < mas.length; i++) {
            mas[i] = rand.nextDouble() * 10;
            System.out.print(mas[i] + " ");
        }

        System.out.println("\n\nПроверяем позиции:");


        for (int i = 0; i < mas.length; i++) {
            int position = i + 1;


            boolean isPrime = true;


            if (position < 2) {
                isPrime = false;
            }


            for (int j = 2; j < position; j++) {
                if (position % j == 0) {
                    isPrime = false;
                    break;
                }
            }


            if (isPrime) {
                System.out.println("Позиция " + position + " - ПРОСТОЕ! Добавляем " + mas[i]);
                sum = sum + mas[i];
            } else {
                System.out.println("Позиция " + position + " - НЕ простое");
            }
        }

        System.out.println("\nСумма чисел на простых позициях: " + sum);
    }
}