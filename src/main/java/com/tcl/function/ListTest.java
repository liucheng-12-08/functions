package com.tcl.function;

import java.util.*;

/**
 * @Title
 * @Description ListTest
 * @Program function
 * @Author ex_cheng1.liu
 * @Version 1.0
 * @Date 2025-08-31 14:31
 * @Copyright Copyright (c) 2025 TCL Inc. All rights reserved
 **/
public class ListTest {
    /**
     * List操作
     * 1、创建ArrayList
     * 2、创建LinkedList
     * 3、添加元素
     * 4、获取元素
     * 5、修改元素
     * 6、根据值删除元素
     * 7、根据索引删除元素
     * 8、检查是否包含某元素
     * 9、获取列表长度
     * 10、清除列表
     * 11、for循环遍历List
     * 12、增强for循环遍历List
     * 13、迭代器遍历List
     */
    public static void main(String[] args) {
        // 1、创建ArrayList 结果: [1, 2, 3]
        List<String> arrayList = new ArrayList<>();
        List<String> arrayList1 = new ArrayList<>(Arrays.asList("1", "2", "3"));
        System.out.println(arrayList1);
        // 2、创建LinkedList 结果: [1, 2, 3]
        List<String> linkedList = new LinkedList<>();
        List<String> linkedList1 = new LinkedList<>(Arrays.asList("1", "2", "3"));
        System.out.println(linkedList1);
        // 3、添加元素 结果: [4]
        arrayList.add("4");
        System.out.println(arrayList);
        // 4、获取元素 结果: 4
        System.out.println(arrayList.get(0));
        // 5、修改元素 结果: [10]
        arrayList.set(0, "10");
        System.out.println(arrayList);
        // 6、根据值删除元素  结果: [10]
        arrayList.remove("2");
        System.out.println(arrayList);
        // 7、根据索引删除元素 结果: []
        arrayList.remove(0);
        System.out.println(arrayList);
        // 8、检查是否包含某元素 结果: false
        System.out.println(arrayList.contains("3"));
        // 9、获取列表长度 结果: 0
        System.out.println(arrayList.size());
        // 10、清除列表 结果: []
        arrayList1.clear();
        System.out.println(arrayList1);
        // 11、for循环遍历List
        for (int i = 0; i < linkedList1.size(); i++) {
            // System.out.println(linkedList1.get(i));
        }
        // 12、增强for循环遍历List
        for (String item : linkedList) {
            // System.out.println(item);
        }
        // 13、迭代器遍历List
        Iterator<String> iterator = linkedList1.iterator();
        while (iterator.hasNext()) {
            // System.out.println(iterator.next());
        }
    }
}
