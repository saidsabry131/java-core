package org.example.mapExample;

import javax.xml.catalog.Catalog;
import java.util.*;

public class Example1 {
    public static void main(String[] args) {
        // Using Map.of() to create an immutable map
        Map<String,String> map = Map.of(
            "key1", "value1",
            "key2", "value2",
            "key3", "value3"
        );

        Map<Integer,String> map1=new HashMap<>(); // HashMap does not maintain order
        map1.put(1, "value1");
        map1.put(2, "value2");
        map1.put(3, "value3");
        System.out.println(map1);

        Map<Integer,String> map2=new LinkedHashMap<>();// LinkedHashMap maintains insertion order
        map2.put(1, "value1");
        map2.put(2, "value2");
        map2.put(3, "value3");
        map2.put(1, "value4"); // This will overwrite the value for key 1
        System.out.println(map2);
        Map<Integer,String> map3=new TreeMap<>(Collections.reverseOrder());// TreeMap sorts the keys in natural order

        map3.put(3, "value3");
        map3.put(1, "value1");
        map3.put(2, "value2");
        System.out.println(map3);
//        map.put("key4", "value");
       // System.out.println(map);

        System.out.println("-------------------");
        map2.forEach((k,v)->{
            System.out.println("Key: " + k + ", Value: " + v);
        });
        System.out.println("-------------------");
        for(Map.Entry<Integer,String> entry :map3.entrySet())
        {
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
        }
    }
}
