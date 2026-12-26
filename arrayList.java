
import java.util.ArrayList;

class arrayList{
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();

        names.add("Dhruv");
        names.add("Ishita");
        names.add("Sameer");

        names.remove(2);

        System.out.println(names);
    }
}