
// 1.	Demonstrate use of ArrayList to store and print student names.

/* import java.util.ArrayList;

class Main{
    public static void main(String[] args) {
        ArrayList<String> name = new ArrayList<>();
        name.add("vishal");
        name.add("honey");
        name.add("ujjwal");
        name.add("Sarthak");
        name.add("sumit");

        System.out.println("list of names :"+name);
        //  for iteration:
        System.out.println("list of names:");
        for(String names: name){
            System.out.println(names);
        }
    }
} */


//  3.	Use HashSet to remove duplicate elements from an array.

/* import java .util.HashSet;
import java.util.*;

class Main{
    public static void main(String[] args) {
        int [] arr = {1,2,2,3,5,4,9,4,6,7,8};

        HashSet<Integer> hs = new HashSet<>();
        for(int number : arr){
            hs.add(number);
        }
        System.out.println("Array without duplicate:"+hs);

    }
} */


// 4.	Write a program using HashMap to store roll numbers and names.

/* import java.util.*;

class Main{
    public static void main(String[] args) {
        HashMap<Integer,String> hm = new HashMap<>();
        hm.put(1,"vishal");
        hm.put(2,"sumit");
        hm.put(3,"Sarthak");
        hm.put(4,"Ujjwal");
        hm.put(5,"Sumit 2");

        for (Map.Entry<Integer, String> en : hm.entrySet()) {
        System.out.println("Roll num:"+ en.getKey() +" " +"Names:" + en.getValue());
            
        }
    } 
}*/

// 6.	Demonstrate ArrayList operations in Java by creating a program that performs insertion, removal, and iteration of elements.

/* import java.util.*;

class Main{
    public static void main(String[] args) {
        ArrayList<String> name = new ArrayList<>();
        // Insertion :
        name.add("Vishal");
        name.add("Sarthak");
        name.add("Ujjwal");
        name.add("Sumit");
        System.out.println("Insertion order:"+name);

        // Removal :
        name.remove("Ujjwal");   //  remove by value
        name.remove(3);         // remove by index
        System.out.println("list after removal:" + name);

        // iteration:
        for(String names : name){
            System.out.println("List of names:" +names);
        } 
    }
} */


// 2.	Write a program using LinkedList for playlist management (add, remove, search songs).

import java.util.*;

class Main{
    public static void main(String[] args) {
        LinkedList<String> playlist = new LinkedList<>();

        // add song:
        playlist.add("Kesariya");
        playlist.add("Perfect");
        playlist.add("Butterfly");
        playlist.add("Bapu Zimedaar");

        System.out.println("Playlist after added song:" + playlist);

        //  removal song:
        playlist.remove(2);
        System.out.println("Playlist after song removed:"+playlist);

        // Search song:
        String song = "Blind love";
        if (playlist.contains(song)){
            System.out.println("Song found " + song);
        }
        else{
            System.out.println("Song not found:  Try another song.");
        }

    }
}