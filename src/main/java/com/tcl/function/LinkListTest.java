package com.tcl.function;

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

/**
 * @Title
 * @Description LinkListTest
 * @Program function
 * @Author ex_cheng1.liu
 * @Version 1.0
 * @Date 2025-08-31 14:43
 * @Copyright Copyright (c) 2025 TCL Inc. All rights reserved
 **/
public class LinkListTest {
    /**
     * 链表测试
     1、创建链表
     2、添加到尾部
     3、添加到头部
     4、添加到尾部
     5、获取第一个元素
     6、获取最后一个元素
     7、获取指定索引的元素
     8、修改元素
     9、移除头部元素
     10、移除头部元素
     11、移除尾部元素
     12、移除指定索引元素
     13、检查链表是否为空
     14、获取链表大小
     15、清空链表
     16、增强for遍历
     17、迭代器遍历
     18、列表迭代器遍历
     19、自定义链表
     */
    /**
     * 定义链表
     */
    static class ListNode {
        int val;
        ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
        public ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    /**
     * 打印链表
     */
    public static void printList(ListNode head) {
        ListNode current = head;
        while (current != null) {
            System.out.println(current.val + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    /**
     * 插入节点到链表头部
     */
    public static ListNode insertAtHead(ListNode head, int val) {
        ListNode newNode = new ListNode(val);
        newNode.next = head;
        return newNode;
    }

    /**
     * 插入节点到链表尾部
     */
    public static ListNode insertAtTail(ListNode head, int val) {
        ListNode newNode = new ListNode(val);
        if (head == null) {
            return newNode;
        }
        ListNode current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
        return head;
    }

    /**
     * 删除链表中的节点
     */
    public static ListNode deleteNode(ListNode head, int val) {
        if (head == null) {
            return null;
        }
        if (head.val == val) {
            return head.next;
        }
        ListNode current = head;
        while (current.next != null && current.next.val != val) {
            current = current.next;
        }
        if (current.next != null) {
            current.next = current.next.next;
        }
        return head;
    }


    /**
     * 链表操作
     */
    public static void main(String[] args) {
        // 1、创建链表
        LinkedList<Integer> linkedList = new LinkedList<>();
        LinkedList<Integer> linkedList1 = new LinkedList<>(Arrays.asList(1, 2, 3));
        // 结果: []
        System.out.println(linkedList);
        // 结果: [1, 2, 3]
        System.out.println(linkedList1);
        // 2、添加到尾部
        linkedList.add(1);
        linkedList.add(3);
        linkedList.add(4);
        // 3、添加到头部
        linkedList.addFirst(0);
        // 4、添加到尾部
        linkedList.addLast(2);
        // 结果: [0, 1, 3, 4, 2]
        System.out.println(linkedList);
        // 5、获取第一个元素 结果: 0
        System.out.println(linkedList.getFirst());
        // 6、获取最后一个元素 结果: 2
        System.out.println(linkedList.getLast());
        // 7、获取指定索引的元素 结果: 0
        System.out.println(linkedList.get(0));
        // 8、修改元素
        linkedList.set(0, 10);
        // 9、移除头部元素
        linkedList.remove();
        // 10、移除头部元素
        linkedList.removeFirst();
        // 11、移除尾部元素
        linkedList.removeLast();
        // 12、移除指定索引元素
        linkedList.remove(1);
        // 结果: [3]
        System.out.println(linkedList);
        // 13、检查链表是否为空 结果: false
        System.out.println(linkedList.isEmpty());
        // 14、获取链表大小 结果: 1
        System.out.println(linkedList.size());
        // 15、清空链表
        linkedList.clear();
        // 16、增强for遍历
        for (Integer item : linkedList) {
            // System.out.println(item);
        }
        // 17、迭代器遍历
        Iterator<Integer> iterator = linkedList.iterator();
        while (iterator.hasNext()) {
            // System.out.println(iterator.next());
        }
        // 18、列表迭代器遍历
        ListIterator<Integer> listIterator = linkedList.listIterator();
        while (listIterator.hasPrevious()) {
            // System.out.println(listIterator.previous());
        }
        // 19、自定义链表
        ListNode head = new ListNode(1);
        head = insertAtHead(head, 0);
        head = insertAtTail(head, 2);
        head = insertAtTail(head, 3);
        // 结果: 0 -> 1 -> 2 -> 3 -> null
        printList(head);
        head = deleteNode(head, 2);
        // 结果: 0 -> 1 -> 3 -> null
        printList(head);
    }
}
