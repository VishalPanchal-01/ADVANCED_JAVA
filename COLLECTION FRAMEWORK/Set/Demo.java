
import java.util.*;

/* class Demo{
    public static void main(String[] args) {
        Set<Integer> st = new HashSet<>();
        st.add(10);
        st.add(20);
        st.add(30);
        st.add(40);
        System.out.println("Set: " +st);
        st.remove(20);
        System.out.println(st);
        // System.out.println(st.contains(50));
        st.size();
        // st.isEmpty();
        // st.clear();
        System.out.println(st);
    }
} */

//  hash set:
/* class Demo{
    public static void main(String[] args) {
        HashSet<Integer> hs = new HashSet<>();
        hs.add(10);
        hs.add(15);
        hs.add(20);
        hs.add(10);
        System.out.println("The hashSet is :"+hs);
        hs.clear();
        System.out.println("The hashSet is :"+hs);
        System.out.println("The hashSet is :"+hs.isEmpty());     
    }
} */

// Linked hash set:

/* class Demo{
    public static void main(String[] args) {
        LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
        lhs.add(10);
        lhs.add(20);
        lhs.add(30);
        lhs.add(10);
        System.out.println("The linked hash set :" + lhs);
        System.out.println("The linked hash set :" + lhs.isEmpty());
        System.out.println("The linked hash set :" + lhs.size());
    }
} */

//  Tree set:

class Demo{
    public static void main(String[] args) {
        TreeSet<Integer> ts = new TreeSet<>();
        ts.add(40);
        ts.add(70);
        ts.add(30);
        ts.add(10);
        System.out.println("The tree set :" +ts);

        System.out.println("The tree set :" +ts.size());
        System.out.println("The tree set :" +ts.isEmpty());
        System.out.println("The tree set :" +ts.first());
        System.out.println("The tree set :" +ts.last());
        System.out.println("The tree set :" +ts.higher(30));
        System.out.println("The tree set :" +ts.lower(10));
    }
}