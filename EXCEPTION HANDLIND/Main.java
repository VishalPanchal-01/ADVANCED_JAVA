
import java.util.*;

/* class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] arr = {10,20,30,40,50};
        // System.out.println("Eneter an array index");
        try {
        System.out.println("Array index :"+arr[5]);
            
        } catch (ArithmeticException e) {
            System.out.println("error: index out of bound.");
        }
        System.out.println("Program ended safely.");
    }
} */

//  multiple catch block:

class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = {10,20,30,40};
        System.out.println("Enter index:");
        int index = sc.nextInt();
        System.out.println("Enetr num:");
        int nume = sc.nextInt();
        System.out.println("Enetr deno:");
        int deno = sc.nextInt();

        try {
            int result = nume/deno;
            System.out.println("Array:"+arr[index]);
            System.out.println("The result is:" + result);

        }catch(ArithmeticException e){
            System.out.println("Cannot divide zero.");
        }
         catch (ArrayIndexOutOfBoundsException  e) {
            System.out.println("Erroe : index out of bound.");
        }
        System.out.println("program ended safely.");
    }
}