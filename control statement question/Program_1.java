//  WAP to find the largest of two numbers:

 /* public class Program_1{
    public static void main(String[] args) {
        int a = 20;  
        int b = 30;

        if(a>b){
            System.out.println("A is greator.");
        } 
        else{
            System.out.println("B is greator.");
        }

    }

} */

//   WAP to find the largest of Three numbers:

import java.util.Scanner;

public class Program_1{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter First Number :");
        int a = sc.nextInt();
        System.out.println("Enter Second Number :");
        int b = sc.nextInt();
        System.out.println("Enter Third Number :");
        int c = sc.nextInt();

        /* if(a>b && a>c){
            System.out.println("A is greator.");
        }

        else if(b>a && b>c){
            System.out.println("B is greator.");
        }

        else{
            System.out.println("C is greator.");
        } */

       if(a>b){
        if(a>c){
            System.out.println("A is greator.");
        }
        else{
            System.out.println("C is greator.");
        }
       }
       else if(b>c){
        System.out.println("B is greator.");
       }
       else{
        System.out.println("C is greator.");
       }

    }
}