package Maps;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public class HashMapDemo {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(11,"Akashit");
        map.put(2,"Neha");
        map.put(31,"Shubham");

        System.out.println(map);

        String student = map.get(31);
        System.out.println(student);

        String s = map.get(66);
        System.out.println(s);

        System.out.println(map.containsKey(2));;
        System.out.println(map.containsValue("Shubham"));

        for (int i : map.keySet()) {
            System.out.println(map.get(i));
        }

        Set<Map.Entry<Integer, String>> entries = map.entrySet();
        for (Map.Entry<Integer, String> entry : entries) {
            entry.setValue(entry.getValue().toUpperCase());
        }
        System.out.println(map);
    }
}
