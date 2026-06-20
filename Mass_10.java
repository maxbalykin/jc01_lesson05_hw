import java.util.Random;

public class Mass_10 {

    public static void main(String[] args) {
        Random rand = new Random();
        int n = 10;
        int[] mas = new int[n];


        for (int i = 0; i < mas.length; i++) {
            mas[i] = rand.nextInt(20) - 10;

            System.out.print(mas[i] + " ");
        }
        System.out.println("Результат: \n");

        for (int i = 0; i < mas.length; i++) {
            if(mas[i]>i){
            System.out.print(mas[i] + " ");}



    }
}}