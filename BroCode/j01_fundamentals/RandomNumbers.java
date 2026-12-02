package BroCode.j01_fundamentals;

import java.util.Random;

public class RandomNumbers {
    public static void main(String[] args){
        Random random = new Random();

        int number1;
        double number2;
        boolean isHeads;

        number1 = random.nextInt(1,6+1); // first inclusive, second exclusive
        number2 = random.nextDouble();

        isHeads = random.nextBoolean();

        System.out.println(number1);
        System.out.println(number2);

        if(isHeads){
            System.out.println("HEADS");
        }else {
            System.out.println("TAILS");
        }

        // ================================
        System.out.println(Math.PI);
        System.out.println(Math.E);

        System.out.println(Math.pow(2, 3));
        System.out.println(Math.abs(-5));
        System.out.println(Math.sqrt(9));
        System.out.println(Math.round(3.145));
        System.out.println(Math.ceil(3.09));
        System.out.println(Math.floor(3.99));
        System.out.println(Math.max(-5,5));
        System.out.println(Math.min(-5,5));

    }
}
