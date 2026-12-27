import java.util.*;
class iterators{
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Dhruv");
        names.add("Walia");
        names.add("Ishita");

        Iterator<String> iterator = names.iterator();

        while(iterator.hasNext()){
            System.out.println(iterator.next());
        }
    }
}