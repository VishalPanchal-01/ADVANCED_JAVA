// 1.	Create two threads: one prints even numbers, the other prints odd numbers.

class Even extends Thread{
    public void run(){
        for(int i =2; i<21; i+=2){
            System.out.println("Even number:"+i);
        }
    }
}
class Odd extends Thread{
    public void run(){
        for(int i =1; i<20; i+=2){
            System.out.println("Odd number:"+i);
        }
    }
}
public class Main{
public static void main(String[] args) {
    Even e = new Even();
    Odd o = new Odd();

    e.start();
    o.start();
}
}