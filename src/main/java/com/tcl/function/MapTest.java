package com.tcl.function;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

/**
 * @Title
 * @Description MapTest
 * @Program function
 * @Author ex_cheng1.liu
 * @Version 1.0
 * @Date 2025-08-31 14:37
 * @Copyright Copyright (c) 2025 TCL Inc. All rights reserved
 **/
public class MapTest {
    /**
     * Map集合
     * 1、创建HashMap
     * 2、创建LinkedHashMap
     * 3、创建TreeMap
     * 4、获取值
     * 5、删除某个key
     * 6、检查是否包含键
     * 7、检查是否包含值
     * 8、清空Map
     * 9、获取Map大小
     * 10、如果不存在则设置为"1"，如果存在保持原值不变
     * 11、遍历键
     * 12、遍历值
     * 13、遍历键值对
     */
    /**
     * Map操作
     */
    public static void main(String[] args) {
        // 1、创建HashMap 结果: {1=1, 2=2}
        Map<Integer, String> hashMap = new HashMap<>();
        hashMap.put(1, "1");
        hashMap.put(2, "2");
        System.out.println(hashMap);
        // 2、创建LinkedHashMap 结果: {1=1, 2=2}
        Map<Integer, String> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put(1, "1");
        linkedHashMap.put(2, "2");
        System.out.println(linkedHashMap);
        // 3、创建TreeMap 结果: {1=1, 2=2}
        Map<Integer, String> treeMap = new TreeMap<>();
        treeMap.put(1, "1");
        treeMap.put(2, "2");
        System.out.println(treeMap);
        // 4、获取值 结果: 1
        System.out.println(hashMap.get(1));
        // 5、删除某个key 结果: {2=2}
        linkedHashMap.remove(1);
        System.out.println(linkedHashMap);
        // 6、检查是否包含键 结果: false
        System.out.println(linkedHashMap.containsKey(1));
        // 7、检查是否包含值 结果: false
        System.out.println(linkedHashMap.containsValue("1"));
        // 8、清空Map
        treeMap.clear();
        // 9、获取Map大小 结果: 0
        System.out.println(treeMap.size());
        // 10、如果不存在则设置为"1"，如果存在保持原值不变
        treeMap.putIfAbsent(1, "1");
        // 11、遍历键
        for (Integer key : hashMap.keySet()) {
            System.out.println("key: " + key);
        }
        // 12、遍历值
        for (String val : hashMap.values()) {
            System.out.println("value: " + val);
        }
        // 13、遍历键值对
        for (Map.Entry<Integer, String> entry : hashMap.entrySet()) {
            System.out.println("Key: " + entry.getKey() + "Value: " + entry.getValue());
        }
    }
}
