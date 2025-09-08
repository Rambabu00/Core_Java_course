package Object_Oriented_Programming.CollectionApi;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class CollectionApi {
    Collection <Integer> arrayList = new ArrayList<Integer>();
    public void arrayList(){
         
        arrayList.add(10);
        arrayList.add(30);
        arrayList.add(2);
        
        Collections.sort((ArrayList<Integer>) arrayList);
        System.out.println("arrayList sorted order is... "+arrayList);
    }

    public void set(){
        Set <Integer> s=new HashSet<Integer>();
         s.add(20);
         s.add(23);
         s.add(1);
         s.addAll(arrayList );
   Set <Integer> s1 = new TreeSet<>(s);
   s1.forEach(value -> System.out.println(value));
   
   
   System.out.println("sorted order by TreeSet method "+ s1);
    }

    public void mapMethod(){
         Map <String, Integer> map = new HashMap<>();
         map.put("obj",20);
         map.put("obj3", 34);
    //   for (String  iterable_element : map.keySet()) {
    //     System.out.println(map.get(iterable_element));
    //   }

    map.forEach((key, value)-> System.out.println(key+" -> "+value));

    }
}
