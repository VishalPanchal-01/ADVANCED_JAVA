/* // checked exception using throws:

 import java.io.*;

class CheckedThrows{
    static void readFile() throws FileNotFoundException{
        FileReader fr = new FileReader("text.txt");
    }
}

class Main{
    public static void main(String[] args) {
        try {
            CheckedThrows.readFile();
        } catch (Exception e) {
            System.out.println("File not found.");
        }
    }
} */ 

//  unchecked exception :

/* class Main{
    public static void main(String[] args) {
        try {
            int num = 10/0;
        } catch (Exception e) {
            System.out.println("exception find.");
        }
    }
} */

//  1.	Write a program to handle divide-by-zero exception.

class Main{
    public static void main(String[] args) {
        try {
            int a = 10;
           int b = 0;
            int result = a/b;
            System.out.println("Result :" + result);
        } catch (ArithmeticException  e) {
            System.out.println("Can not divide by zero.");
        }
        finally{
            System.out.println("Program ended.");
        }
    }
}