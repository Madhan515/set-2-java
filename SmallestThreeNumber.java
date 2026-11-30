package Day8Task.Set2Java;

import java.util.Scanner;

public class SmallestThreeNumber {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if(a <= b && a <= c){
            System.out.println("Smallest Number:" + a);
        } else if(b <= c && c <= a){
            System.out.println("Smallest Number:" + b);
        }else {
            System.out.println("Smallest Number:" + c);
        }
    }
}
