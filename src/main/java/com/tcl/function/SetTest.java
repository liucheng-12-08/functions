package com.tcl.function;

import java.util.*;

/**
 * @Title
 * @Description SetTest
 * @Program function
 * @Author ex_cheng1.liu
 * @Version 1.0
 * @Date 2025-08-31 14:33
 * @Copyright Copyright (c) 2025 TCL Inc. All rights reserved
 **/
public class SetTest {
    /**
     * Set集合操作
     * 1、创建HashSet
     * 2、创建LinkedHashSet
     * 3、创建TreeSet
     * 4、添加元素
     * 5、删除元素
     * 6、检查是否包含某元素
     * 7、获取集合大小
     * 8、清空集合
     * 9、for循环遍历
     * 10、增强for循环遍历
     * 11、迭代器遍历
     */
    /**
     * Set操作
     */
    public static void main(String[] args) {
        // 1、创建HashSet 结果: [1, 2, 3]
        Set<String> hashSet = new HashSet<>();
        Set<String> hashSet1 = new HashSet<>(Arrays.asList("1", "2", "3"));
        System.out.println(hashSet1);
        // 2、创建LinkedHashSet 结果: [1, 2, 3]
        Set<String> linkedHashSet = new LinkedHashSet<>();
        Set<String> linkedHashSet1 = new LinkedHashSet<>(Arrays.asList("1", "2", "3"));
        System.out.println(linkedHashSet1);
        // 3、创建TreeSet 结果: [1, 2, 3]
        Set<String> treeSet = new TreeSet<>();
        Set<String> treeSet1 = new TreeSet<>(Arrays.asList("1", "2", "3"));
        System.out.println(treeSet1);
        // 4、添加元素 结果: [1, 2, 3, 4]
        hashSet1.add("4");
        System.out.println(hashSet1);
        // 5、删除元素 结果: [1, 2, 3]
        hashSet1.remove("4");
        System.out.println(hashSet1);
        // 6、检查是否包含某元素 结果: true
        System.out.println(hashSet1.contains("3"));
        // 7、获取集合大小 结果: 3
        System.out.println(hashSet1.size());
        // 8、清空集合 结果: 0
        hashSet1.clear();
        System.out.println(hashSet1.size());
        // 9、for循环遍历 （注意：Set不支持通过索引访问元素）
        for (int i = 0; i < linkedHashSet1.size(); i++) {

        }
        // 10、增强for循环遍历
        for (String item : linkedHashSet1) {
            // System.out.println(item);
        }
        // 11、迭代器遍历
        Iterator<String> iterator = linkedHashSet1.iterator();
        while (iterator.hasNext()) {
            // System.out.println(iterator.next());
        }
    }
}
