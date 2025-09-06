import java.util.*;

// List, Map, Set, ImmutableList

public class Test {
    public static void main(String[] args) {
        List<Integer> arr = new ArrayList<>();
        Map<String, Integer> marks = new HashMap<>();

        marks.put("rahul", 100);
        marks.put("simmy", 200);

        for(Map.Entry<String, Integer> entry: marks.entrySet()){
            System.out.println(entry.getKey());
            System.out.println(entry.getValue());
        }
        // List, Map, Set, ImmutableList

        // System.out.println(marks.get("rohit") > 10);
        Optional<Integer> marksOfRohit = Optional.ofNullable(marks.get("rohit"));
        System.out.println(marksOfRohit);
        if(marksOfRohit.isPresent()){

        }else{
            System.out.println("I am not present");
        }
    }
}