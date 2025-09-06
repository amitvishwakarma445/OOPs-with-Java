package Unit_4;


import java.util.*;


public class HashMapExample {

    public static void main(String[] args) {
        HashMap<String,Integer> map = new HashMap<>();
        map.put("india",120);
        map.put("china",150);
        map.put("usa",30);
        System.out.println(map.keySet());
        System.out.println(map.values());
        System.out.println(map);
        for (Map.Entry<String,Integer> x : map.entrySet()){
//            System.out.println(x.getKey() +" "+x.getValue());
            System.out.println(x);
        }
//        Set set = map.entrySet();
//        Iterator itr = set.iterator();
//        while (itr.hasNext()){
//            Map.Entry m = (Map.Entry)itr.next();
//            System.out.println(m.getKey()+" "+m.getValue());
//        }

    }
}
