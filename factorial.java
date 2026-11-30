package Day8Task.Set2Java;

import java.util.Scanner;

public class factorial {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter a number:");
            int a = sc.nextInt();

            int fact = 1;

            for (int i = 1; i <= a; i++) {
                fact = fact * i;
            }
            System.out.println("Factorial:" + fact);
        }
    }
}
