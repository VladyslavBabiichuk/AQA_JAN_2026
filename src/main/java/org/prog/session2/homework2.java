package org.prog.session2;
// Генеруємо рандомне число для i та j  коли число яке вийде в результаті i-j можна буде подіоити без залишку зупинити виконання .
import java.util.Random;

public class homework2 {

    public static void main(String[] args) {
        int i = 0;
        int j = 0;
        Random random = new Random();
        while (true) {
            i = random.nextInt(1000);
            j = random.nextInt(1000);
            System.out.println("i = " + i);
            System.out.println("j = " + j);
            if ((i - j) % 7 == 0);
            {
                System.out.println("BREAK ON i%7 = 0");
                break;
            }
        }
    }
}