package com.tcl.function;

import java.util.*;

/**
 * @Title
 * @Description Stack
 * @Program function
 * @Author ex_cheng1.liu
 * @Version 1.0
 * @Date 2025-08-31 14:41
 * @Copyright Copyright (c) 2025 TCL Inc. All rights reserved
 **/
public class StackTest{
    /**
     * 栈
     * 1、基于Stack创建栈
     * 2、基于ArrayDeque的栈
     * 3、基于LinkedList的栈
     * 4、入栈
     * 5、出栈
     * 6、查看栈顶元素但不弹出
     * 7、是否为空
     * 8、获取栈的大小
     * 9、增强for遍历
     * 10、基于迭代器遍历
     **/
    /**
     * 栈操作
     */
    public static void main(String[] args) {
        // 1、基于Stack创建栈
        Stack<Integer> stack = new Stack<>();
        // 2、基于ArrayDeque的栈
        Deque<Integer> arrayDeque = new ArrayDeque<>();
        // 3、基于LinkedList的栈
        Deque<Integer> linkedDeque = new LinkedList<>();
        // 4、入栈
        stack.push(1);
        stack.push(2);
        stack.push(3);
        // 结果: [1, 2, 3]
        System.out.println(stack);
        // 5、出栈 结果: 3
        System.out.println(stack.pop());
        // 6、查看栈顶元素但不弹出 结果: 2
        System.out.println(stack.peek());
        // 7、是否为空 结果: true
        System.out.println(arrayDeque.isEmpty());
        // 8、获取栈的大小 结果: 0
        System.out.println(linkedDeque.size());
        // 9、增强for遍历
        for (Integer item: stack) {
            // System.out.println(item);
        }
        // 10、基于迭代器遍历
        Iterator<Integer> iterator = stack.iterator();
        while (iterator.hasNext()) {
            // System.out.println(iterator.next());
        }
    }
}
