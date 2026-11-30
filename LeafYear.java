package Day8Task.Set2Java;

import java.util.Scanner;

public class LeafYear {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter a year :");
            int year = sc.nextInt();

            if(year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)){
                System.out.println(year + "is a Leaf year!!");
            } else {
                System.out.println(year + "is a not Leaf year!!");
            }
        }
    }   
}
