
/* import java.io.FileOutputStream;
import java.io.IOException;
class Main{
    public static void main(String[] args) {
        try {
            FileOutputStream fos = new FileOutputStream("data.txt");
            String text = "Welcome to this page.";
            byte[]bytes = text.getBytes();
            fos.write(bytes);
            fos.close();
            System.out.println("Data written successfully.");
        } catch (IOException e) {
            System.out.println("Error While Writting File.");
        }
    }
} */

//  Reading data through byte stream:

/* import java.io.FileInputStream;
import java.io.IOException;

class Main{
    public static void main(String[] args) {
        try {
           FileInputStream fis = new FileInputStream("data.txt");
           int i ;
           while((i=fis.read())!=-1){
               System.out.println((char)i); 
           }
           fis.close();

        } catch (IOException e) {
            System.out.println("Error While reading file.");
        }
    }
} */

// 3.	Write a program that copies an image file from one location to another
/* import java.io.*;

class Main{
    public static void main(String[] args) {
        try {
            FileInputStream fis = new FileInputStream("Source.jpg");
            FileOutputStream fos = new FileOutputStream("Destination.jpg");

            byte [] buffer = new byte[1024];
            int readbyte;

            while((readbyte =fis.read(buffer))!=-1){
            fos.write(buffer,0,readbyte);
            }
            fis.close();
            fos.close();

            System.out.println("Image copied successfully.");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
} */

//  4.	Create a user-defined exception InvalidAgeException.

/* class InValidAgeException extends Exception{

    public InValidAgeException(String message) {
        super(message);
    }
    
}

class Main{
    static void checkAge(int age) throws InValidAgeException{
        if(age<18){
            throw new InValidAgeException("age is not valid.");
        }
        else{
            System.out.println("Eligible for voting.");
        }
  
    }
    public static void main(String[] args) {
        try{
            checkAge(15);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
} */


//  5.	Demonstrate try–catch–finally with multiple catch blocks.

/* class Main {
    public static void main(String[] args) {

        try {
            int a = 10;
            int b = 0;

            int result = a / b;       
            int[] arr = {1, 2, 3};
            System.out.println(arr[5]); 
        }

        catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception: Cannot divide by zero");
        }

        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Out of Bounds Exception");
        }

        catch (Exception e) {
            System.out.println("General Exception occurred");
        }

        finally {
            System.out.println("Finally block always executes");
        }
    }
}
 */

//  6.	Write a java program to create own exception for Negative Value Exception if the user enters negative value

import java.util.Scanner;

class NegativeValueException extends Exception{

    public NegativeValueException(String message) {
        super(message);
    }
}

class Main{
    static void checkValue(int value) throws NegativeValueException{
        if(value<0){
            throw new NegativeValueException("Negative value is not allowed.");
        }
        else{
            System.out.println("please enter positive value.");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try{
        System.out.println("Enter Number:");
        int num = sc.nextInt();
        checkValue(num);
        }catch(NegativeValueException e){
            System.out.println(e.getMessage());
        }
    }
}