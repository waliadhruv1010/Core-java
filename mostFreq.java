
import java.util.*;

class mostFreq{
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6,6,7};

        HashMap<Integer,Integer> map = new HashMap<>();

        for(int num : arr){
            map.put(num,map.getOrDefault(num, 0)+1);
        }

        int answer = -1;
        int maxFrequency =0;

        for(Map.Entry<Integer,Integer> entry : map.entrySet()){
            if(entry.getValue()>maxFrequency){
                maxFrequency = entry.getValue();
                answer = entry.getKey();
            }
        }

        System.out.println("Element : " + answer);
        System.out.println("Frequency : " + maxFrequency);
    }
}