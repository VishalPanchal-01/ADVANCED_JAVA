// WAP to print a multiplication table.

import java.util.Scanner;

/* public class Program_7{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number :");
        int num  = sc.nextInt();

        for(int i=1; i<=10; i++){
            System.out.println(num + " * " + i + " = " + num*i );
        }


    }
} */

public class Program_7{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your number : ");
        int num = sc.nextInt();

        int i = 1;

        while (i<=10){
            System.out.println(num + " * " + i + " = " + num*i); 
            i+=1;
            
        }



    }
}