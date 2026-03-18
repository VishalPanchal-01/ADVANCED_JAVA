
/* abstract class Vehicle{
    int no_of_tyres;

    void display(){
        System.out.println("The Vehicle has"+no_of_tyres+ "tyres.");
    }
    abstract void start();
} 
class Car extends Vehicle{

    public Car() {
        no_of_tyres = 4;
    }
    void start(){
        System.out.println("Car start by key.");
    }
}
class Scooter extends Vehicle{

    public Scooter() {
        no_of_tyres = 2;
    }
    void start(){
        System.out.println("The Scooter strt by kick.");
    }
}
class Main{
    public static void main(String[] args) {
        Vehicle v1 = new Car();
        v1.start();
        v1.display();
        Vehicle v2 = new Scooter();
        v2.start();
        v2.display();
    }
} */

//  100% abstraction by using interface:

interface Vehicle{
    abstract void start();
    abstract void stop();
}
class Car implements Vehicle{
    public void start(){
        System.out.println("Car is starting.");
    }
    public void stop(){
        System.out.println("CAr is stopping.");
    }
}
class Main{
    public static void main(String[] args) {
        Vehicle c = new Car();
        c.start();
        c.stop();
    }
}