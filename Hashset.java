
import java.util.*;

class Hashset{
    public static void main(String[] args) {
      //Remove the duplicate fromt the arrayList  

      ArrayList<Integer> list = new ArrayList<>(Arrays.asList(10,10,2,2,2,4,5));

      HashSet<Integer> set = new HashSet<>(list);

      System.out.println(set);
    }
}