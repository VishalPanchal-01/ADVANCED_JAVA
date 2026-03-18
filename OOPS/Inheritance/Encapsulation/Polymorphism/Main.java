
/* class Test{
    int add(int a, int b){
        return a+b;
    }
    int add(int a , int b , int c){
        return a+b+c;
    }
}
class Main{
    public static void main(String[] args) {
        Test t = new Test();
        int result = t.add(10,20);
        System.out.println("result :"+ result);
    }
} */

//  method overriding:

class Animal{
    void sound(){
        System.out.println("Animal makes a sound. ");
    }
}
class Dog extends Animal{
    void sound(){
        System.out.println("Dog barks.");
    }
}
class Main{
    public static void main(String[] args) {
        // Animal a = new Animal();
        Animal a = new Animal();
        a.sound();

    }
}