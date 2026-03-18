// WAP to create calculator using switch statemnet.

import java.util.Scanner;

public class Program_6{
    public static void main(String[] args) {

        Scanner sc  =  new Scanner(System.in);
        System.out.println("Enter your First number : ");
        double num1 = sc.nextDouble();

        System.out.println("Enetr your Secind number : ");
        double num2  = sc.nextDouble();

        System.out.println("Choose operation :");
        System.out.println("choice 1 : Addition (+)");
        System.out.println("choice 2 : Subtracton (-)");
        System.out.println("choice 3 : multiplication (*)");
        System.out.println("choice 4 : Division (/)");

        System.out.println("Enter your choice :");
        int choice = sc.nextInt();

        double result ;

        switch(choice){
            case 1:
                result = num1 + num2 ;
                System.out.println("Result = " + result);
                break;

            case 2:
                result = num1 - num2;
                System.out.println("Result = " + result);
                break;

            case 3:
                result = num1 * num2;
                System.out.println("Result = " + result);
                break;

            case 4:
                if(num2!=0){
                    result = num1/num2;
                    System.out.println("Result =" + result);
                }
                else{
                    System.out.println("cannot divide by zero, num2 must be greator than 0");
                }
                break;

            default:
                System.out.println("please enter valid operator.");    

        }

    }
}