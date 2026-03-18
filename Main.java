
class Main{
    static void checkAge(int age){
        if (age<18){
            throw new ArithmeticException("Not eligible to vote");
        }
        else{
            System.out.println("Ekigible to vote.");
        }  
    }      
        public static void main(String[] args)  {
            try {
                checkAge(16);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
    }  
}