
import java.util.LinkedList;

class LL{
    public static void main(String[] args) {
        LinkedList<String> names = new LinkedList<>();

        names.add("Dhruv");
        names.addFirst("Walia");
        names.addLast("Ji");

        System.out.println(names);

        names.removeFirst();
        names.removeLast();

        System.out.println(names);
    }
}