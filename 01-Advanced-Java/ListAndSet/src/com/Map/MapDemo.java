package com.Map;
import java.util.*;

public class MapDemo {
    public static void main(String[] args){
        Map<String, String> map = new HashMap<>();

//      put添加或修改
        map.put("first", "1");
        map.put("second", "2");
        map.put("third", "3");
        map.put("fourth", "4");
//      删除
        map.remove("third");

//      清空
//      map.clear();
/*
        System.out.println(map.size());
        System.out.println(map.isEmpty());
        System.out.println(map.containsKey("first"));
        System.out.println(map.containsValue("1"));
        System.out.println(map);*/

//        遍历：1.键找值
        Set<String> keySet = map.keySet();
/*        keySet.forEach(key -> {
            System.out.println(key + ":" + map.get(key));
        });*/
/*        for (String key : keySet) {
            System.out.println(key + ":" + map.get(key));
        }*/
/*        Iterator<String> iterator = keySet.iterator();
        while (iterator.hasNext()) {
            String key = iterator.next();
            System.out.println(key + ":" + map.get(key));
        }*/
//        遍历：2.键值对
/*        Set<Map.Entry<String, String>> entries = map.entrySet();
        entries.forEach(entry -> {
            System.out.println(entry.getKey() + ":" + entry.getValue());
        });*/
//        遍历：3.lambda
        map.forEach((key, value) -> {
            System.out.println(key + ":" + value);
        });
    }
}
