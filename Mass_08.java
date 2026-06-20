import java.util.Random;

public class Mass_08 {

    public static void main (String[] args) {
        Random rand = new Random();
        int n = 10;
        int[] mas = new int[n];
        int o, p, z;
        o = 0;
        p = 0;
        z = 0;

        for (int i = 0; i <mas.length; i++) {
            mas[i] = rand.nextInt(20) - 10;

            if (mas[i]>0){p++;}
            else if (mas[i]==0){z++;}
            else {o++;}

            System.out.print(  mas[i] + " ");

        }
        System.out.println("\nПоложительных чисел: " + p);
        System.out.println("Числа равные нулю: " + z);
        System.out.println("Отрицательных чисел: " + o);


    }
}
