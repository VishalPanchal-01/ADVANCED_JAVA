
import java.util.*;

class Demo{
    public static void main(String[] args) {
        Map<Integer,String> hm  = new HashMap<>();
        hm.put(1,"vishal");  
        hm.put(2,"Pooja");  
        hm.put(3,"Mohit");  
        System.out.println("The map is :" +hm);
        System.out.println("The map is :" +hm.get(2));
        System.out.println("The map is :" +hm.containsKey(3));
        System.out.println("The map is :" +hm.containsValue("mohit"));
        System.out.println("The map is :" +hm.values());
        System.out.println("The map is :" +hm.remove(3));


    }     
}