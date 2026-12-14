package HashMaps;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

public class HashMapFinal<K, V> {
    private ArrayList<LinkedList<Entity>> list;
    private int size = 0;
    private final float lf = 0.5f;

    public HashMapFinal() {
        list = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            list.add(new LinkedList<>());
        }
    }

    public void put(K key, V value) {
        int hash = hash(key);
        LinkedList<Entity> entities = list.get(hash);

        for (Entity entity : entities) {
            if (keysEqual(entity.key, key)) {
                entity.value = value;
                return;
            }
        }

        entities.add(new Entity(key, value));
        size++;

        if ((float) size / list.size() >= lf) {
            rehash();
        }
    }

    private int hash(K key) {
        return key == null ? 0 : Math.floorMod(key.hashCode(), list.size());
    }

    private boolean keysEqual(K first, K second) {
        return first == second || (first != null && first.equals(second));
    }

    private void rehash() {
        System.out.println("Rehashing...");
        ArrayList<LinkedList<Entity>> old = list;
        list = new ArrayList<>();
        size = 0;

        for (int i = 0; i < old.size() * 2; i++) {
            list.add(new LinkedList<>());
        }

        for (LinkedList<Entity> entities : old) {
            for (Entity entity : entities) {
                put(entity.key, entity.value);
            }
        }
    }

    public V get(K key) {
        int hash = hash(key);
        LinkedList<Entity> entities = list.get(hash);

        for (Entity entity : entities) {
            if (keysEqual(entity.key, key)) {
                return entity.value;
            }
        }
        return null;
    }

    public void remove(K key) {
        int hash = hash(key);
        LinkedList<Entity> entities = list.get(hash);

        Iterator<Entity> iterator = entities.iterator();
        while (iterator.hasNext()) {
            Entity entity = iterator.next();
            if (keysEqual(entity.key, key)) {
                iterator.remove();
                size--;
                return;
            }
        }
    }

    public boolean containsKey(K key) {
        int hash = hash(key);
        LinkedList<Entity> entities = list.get(hash);

        for (Entity entity : entities) {
            if (keysEqual(entity.key, key)) {
                return true;
            }
        }
        return false;
    }

    public int size() {
        return size;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        boolean first = true;

        for (LinkedList<Entity> entities : list) {
            for (Entity entity : entities) {
                if (!first) {
                    sb.append(", ");
                }
                sb.append(entity.key);
                sb.append("=");
                sb.append(entity.value);
                first = false;
            }
        }

        sb.append("}");
        return sb.toString();
    }

    private class Entity {
        K key;
        V value;

        public Entity(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }
}
