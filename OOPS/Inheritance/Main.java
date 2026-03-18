//  Example:

/* class Vehicle{
    void start(){
        System.out.println("Vehicle Start.");
    }
}
class Car extends Vehicle{
    void type(){
        System.out.println("Car is automatic.");
    }
}
public class Main{
    public static void main(String[] args) {
        Car c = new Car();
        c.start();
        c.type();
    }
} */

//  Single inheritance:

/* class BankAccount{
    void type(){
        System.out.println("This is a general BankAccount.");
    }
}
class SavingAccount extends BankAccount{
    void interestRate(){
        System.out.println("Saving Account offers 4% interest rate.");
    }
}
public class Main{
    public static void main(String[] args) {
        SavingAccount s = new SavingAccount();
        s.type();
        s.interestRate();
    }
} */

//  Multilevel inheritance.:

/* class Animal{
    void eat(){
        System.out.println("Animal is eating.");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("Dog is barking.");
    }
}
class Puppy extends Dog{
    void weep(){
        System.out.println("Puppy is weeping.");
    }
}
public class Main{
    public static void main(String[] args) {
        Puppy p = new Puppy();
        p.eat();
        p.bark();
        p.weep();
    }
} */

// Hybrid inheritance:

/* class Animal{
    void eat(){
        System.out.println("Animal is eating.");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("Dog is Barking.");
    }
}
class Cat extends Animal{
    void meow(){
        System.out.println("Cat is meowing.");
    }
}

public class Main{
    public static void main(String[] args) {
        System.out.println("This is about Dog:");
        Dog d = new Dog();
        d.eat();
        d.bark();
        System.out.println("This is about Cat:");
        Cat c = new Cat();
        c.eat();
        c.meow();
    }
} */

//  multiple inheritance:

interface Father{
    void m1();

}
interface Mother{
    void m2();
}
class Son implements Father , Mother{
    public void m1(){
        System.out.println("This is method 1 from Father.");
    }
    public void m2(){
        System.out.println("This is method 2 from Mother.");
    }
}
class Main{
    public static void main(String[] args) {
        Son s = new Son();
        s.m1();
        s.m2();
    }
}