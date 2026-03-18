//  for loop:

public class Main{
    public static void main(String[] args) {
        
        /*for(int i=1; i<=10; i++){
            System.out.print(i + " ");
        }*/

     //   print all even number from 1 to 50 using for loop:   

        /*for (int i=1; i<=50; i++){
            if(i%2==0){
                System.out.print(i +" ");

            }
        } */

    // print the sum of all numbers from 1 to 100 using a for loop:
        int sum =0;
        for (int i =1; i<=100; i++){
            sum+=i;
        }   
        System.out.println(sum);

    }
}