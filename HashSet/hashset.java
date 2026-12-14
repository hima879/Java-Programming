package HashSet;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
public class hashset {
    public static void main(String[] args){
        Set<Integer> set = new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(3);
        System.out.println(set);
        set.remove(2);
        System.out.println(set);
        System.out.println(set.contains(3));
        System.out.println(set.isEmpty());
        System.out.println(set);
        System.out.println(set.size());
        set.clear();

        System.out.println(set);
        System.out.println(set.isEmpty());

        Set<String> names  = new HashSet<>();
        names.add("Himanshi");
        names.add("Karan");
        names.add("John");
        System.out.println(names);
        names.remove("Karan");
        System.out.println(names);
        System.out.println(names.contains("John"));
        System.out.println(names);
        System.out.println(names.isEmpty());
        System.out.println(names.size());
        //names.clear();
        //System.out.println(names);
        //System.out.println(names.isEmpty());
        //
        for(String name:names){
            System.out.println(name);
        }
        names.add("Alice");
        names.add("Bob");
        names.add("Charlie");
        names.forEach(System.out::println);
        Iterator<String> namesIterator  = names.iterator();
        while(namesIterator.hasNext()){
            String name = namesIterator.next();
            System.out.println(name);
        }

        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        System.out.println(numbers);

        // Hashset automatically removes duplicates
        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        System.out.println(uniqueNumbers);
        uniqueNumbers.remove(2);

        List<Integer> uniqueNumbersList = new ArrayList<>(uniqueNumbers);
        System.out.println(uniqueNumbersList);

        // In TreeSet, the elements are stored in a sorted order
        Set<Integer> numberSet = new TreeSet<>();
        numberSet.add(5);
        numberSet.add(3);
        numberSet.add(1);
        numberSet.add(4);
        numberSet.add(2);
        System.out.println(numberSet);

        // LinkedHashSet maintains the insertion order of elements
        Set<String> nameSet = new LinkedHashSet<>();
        nameSet.add("Himanshi");
        nameSet.add("Karan");
        nameSet.add("John");
        System.out.println(nameSet);

        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        System.out.println(stack);
        System.out.println(stack.pop());
        System.out.println(stack);
        System.out.println(stack.peek());
        System.out.println(stack.isEmpty());
        boolean hasDuplicates = hasDuplicates(new int[]{1, 2, 3, 4, 5});
        System.out.println(hasDuplicates);
        System.out.println(hasDuplicates(new int[]{1,2,3,4,5})); 
        System.out.println(hasDuplicates(new int[]{1,2,3,1,5})); 
    }
     
    public static boolean hasDuplicates(int[] nums){
        Set<Integer> seen = new HashSet<>();
        for(int x:nums){
            if(!seen.add(x)) return true;
        }
        return false;
    }
}
