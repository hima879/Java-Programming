package HashMaps;
import java.util.HashMap; 
import java.util.HashSet;
import java.util.Set;
import java.util.TreeMap;
class MapUsingHash{
    private final Entity[] entities;
    public MapUsingHash() {
        entities = new Entity[100];
    }
    public void put(String key, String value){
        int hash = Math.abs(key.hashCode() % entities.length);
        entities[hash] = new Entity(key, value); //not good because it is overriding the previous value if the hash is same 
    }

    public String get(String key){
        int hash  = Math.abs(key.hashCode() % entities.length);
        if(entities[hash] != null && entities[hash].key.equals(key)){
            return entities[hash].value;
        }
        return null;
    }

    public void remove(String key){
        int hash = Math.abs(key.hashCode() % entities.length);
        if(entities[hash] != null && entities[hash].key.equals(key)){
            entities[hash] = null;
        }
    }
    private class Entity{
        String key;
        String value;
        
        public Entity(String key, String value){
            this.key = key;
            this.value = value;
        }
    }
}
public class hashmaps {
    public static void main(String[] args){
        String name = "Himanshi";
        int code = name.hashCode();
        System.out.println(code);

        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Himanshi");
        map.put(2, "John");
        System.out.println(map);
        System.out.println(map.get(1));
        System.out.println(map.get(2));
        
        HashMap<String, Integer> map2 = new HashMap<>();
        map2.put("Karan", 1);
        map2.put("Himanshi", 2);
        map2.put("John", 3);
        map2.put("Kunal", 4);
        System.out.println(map2);
        System.out.println(map2.get("Himanshi"));
        System.out.println(map2.getOrDefault("Alice", 78));
        System.out.println(map2.containsKey("Alice"));
        System.out.println(map2.put("Alice", 78));
        System.out.println(map2.containsKey("Alice"));

        Set<Integer> set = new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(3);     
        System.out.println(set);

        // TreeMap stores in sorted ordered 
        TreeMap<Integer, String> treeMap = new TreeMap<>();
        treeMap.put(3, "Three");
        treeMap.put(1, "One");
        treeMap.put(2, "Two");
        System.out.println(treeMap);
        System.out.println(treeMap.descendingMap());

        MapUsingHash map3 = new MapUsingHash();
        map3.put("Mango", "King of fruits");
        map3.put("Apple", "Keeps doctor away");
        System.out.println(map3.get("Mango"));
        System.out.println(map3.get("Apple"));
        map3.remove("Mango");
        System.out.println(map3.get("Mango"));  

    }
}