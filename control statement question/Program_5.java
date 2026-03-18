// 

import java.util.Scanner;

public class Program_5{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name :");
        String name = sc.nextLine();
        System.out.println("Your name is " + name);

        System.out.println("Enter your Gender :");
        char gender = sc.next().charAt(0);
        System.out.println("Your Gender is " + gender);

        System.out.println("Enter our age");
        int  age = sc.nextInt();
        System.out.println("Your Age is " + age);



    

    }
}