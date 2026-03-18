// WAP to find a factorial of a number.

import java.util.Scanner;

/* public class Program_8{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enterv your number :");
        int num = sc.nextInt();

        int fact = 1;
        for(int i = 1; i<=num; i++){

        
        fact = fact*i;
        
        }
        System.out.println("Factorial of " + num + " is " + fact);
    }
} */

public class Program_8{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number :");
        int num = sc.nextInt();

        int i = 1;
        int fact = 1;
        while(i<=num){
            fact = fact*i;
            i+=1;
        }
            System.out.println("Factorial of " + num + " is " + fact);

    }
}