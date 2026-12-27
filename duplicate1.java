import java.util.*;

public class duplicate1 {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 20, 40, 10};

        HashSet<Integer> seen = new HashSet<>();

        for (int num : arr) {

            if (!seen.add(num)) {
                System.out.println("Duplicate: " + num);
            }
        }
    }
}