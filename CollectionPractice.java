
import java.util.LinkedHashSet;



public class CollectionPractice {
    public static void main(String[] args) {

        String[] username = {"ritesh", "vivek", "ritu", "rinky"};
        int[] marks = {43,23,56,33,24,67,33};

        // LinkedHashMap linkedHashMap = new LinkedHashMap();
        // linkedHashMap.

        LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet<>();
        for(int mark: marks){
            linkedHashSet.add(mark);
        }

        System.out.println(linkedHashSet);


    }
}