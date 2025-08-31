package com.tcl.function;

import java.util.*;
import java.util.concurrent.ArrayBlockingQueue;

/**
 * @Title
 * @Description QueueTest
 * @Program function
 * @Author ex_cheng1.liu
 * @Version 1.0
 * @Date 2025-08-31 14:39
 * @Copyright Copyright (c) 2025 TCL Inc. All rights reserved
 **/
public class QueueTest {
    /**
     * 队列
     * 1、基于LinkedList创建队列 队列先进先出
     * 2、添加元素到队列尾部  如果队列已满，则抛出 IllegalStateException
     * 3、添加元素到队列尾部  如果队列已满，则返回 false
     * 4、移除并返回队列头部的元素 如果队列为空，则抛出 NoSuchElementException
     * 5、移除并返回队列头部的元素 如果队列为空，如果队列为空，则返回 null
     * 6、查看队列头部的元素但不移除 如果队列为空，则抛出 NoSuchElementException
     * 7、查看队列头部的元素但不移除 如果队列为空，则返回 null
     * 8、检查队列是否为空
     * 9、获取队列大小
     * 10、清空队列
     * 11、队列是否包含某元素
     * 12、增强for遍历
     * 13、迭代器遍历
     * 14、优先级队列 基于优先级堆的无界优先级队列。默认情况下，它是一个最小堆，但可以使用自定义比较器实现最大堆
     * 15、双端队列 左头右尾 先进先出
     * 16、阻塞队列 提供阻塞的 put 和 take 方法，分别为队列满时阻塞生产者，队列空时阻塞消费者
     */
    /**
     * 队列操作
     */
    public static void main(String[] args) throws InterruptedException {
        // 1、基于LinkedList创建队列 队列先进先出
        Queue<Integer> linkedQueue = new LinkedList<>();
        // 2、添加元素到队列尾部  如果队列已满，则抛出 IllegalStateException
        linkedQueue.add(1);
        // 3、添加元素到队列尾部  如果队列已满，则返回 false 结果: [1, 2, 3]
        linkedQueue.offer(2);
        linkedQueue.offer(3);
        System.out.println(linkedQueue);
        // 4、移除并返回队列头部的元素 如果队列为空，则抛出 NoSuchElementException 结果: [2, 3]
        linkedQueue.remove();
        System.out.println(linkedQueue);
        // 5、移除并返回队列头部的元素 如果队列为空，如果队列为空，则返回 null 结果: [3]
        linkedQueue.poll();
        System.out.println(linkedQueue);
        // 6、查看队列头部的元素但不移除 如果队列为空，则抛出 NoSuchElementException 结果: 3
        System.out.println(linkedQueue.element());
        // 7、查看队列头部的元素但不移除 如果队列为空，则返回 null 结果： 3
        System.out.println(linkedQueue.peek());
        // 8、检查队列是否为空 结果: false
        System.out.println(linkedQueue.isEmpty());
        // 9、获取队列大小 结果: 1
        System.out.println(linkedQueue.size());
        // 10、清空队列
        linkedQueue.clear();
        // 11、队列是否包含某元素 结果: false
        System.out.println(linkedQueue.contains(1));
        // 12、增强for遍历
        for (Integer item: linkedQueue) {
            // System.out.println(item);
        }
        // 13、迭代器遍历
        Iterator<Integer> iterator = linkedQueue.iterator();
        while (iterator.hasNext()) {
            // System.out.println(iterator.next());
        }

        // 14、优先级队列 基于优先级堆的无界优先级队列。默认情况下，它是一个最小堆，但可以使用自定义比较器实现最大堆
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
        priorityQueue.offer(1);
        priorityQueue.offer(3);
        priorityQueue.offer(2);
        // 结果: [1, 3, 2]
        System.out.println(priorityQueue);
        // 结果: 1
        System.out.println(priorityQueue.poll());
        // 结果: 2
        System.out.println(priorityQueue.poll());
        PriorityQueue<Integer> priorityQueue1 = new PriorityQueue<>((a, b) -> b - a);
        priorityQueue1.offer(1);
        priorityQueue1.offer(5);
        priorityQueue1.offer(4);
        // 结果: [5, 1, 4]
        System.out.println(priorityQueue1);
        // 结果: 5
        System.out.println(priorityQueue1.poll());
        // 结果: 4
        System.out.println(priorityQueue1.poll());

        // 15、双端队列 左头右尾 先进先出
        Deque<Integer> arrayDeque = new ArrayDeque<>();
        Deque<Integer> linkedDeque = new LinkedList<>();
        // add/remove会抛移除
        arrayDeque.addFirst(1);
        arrayDeque.offerFirst(2);
        arrayDeque.offer(3);
        // 结果: [2, 1, 3]
        System.out.println(arrayDeque);
        // offer/poll不会抛异常，会返回true/false
        arrayDeque.addLast(11);
        arrayDeque.offerLast(12);
        arrayDeque.offer(13);
        // 结果: [2, 1, 3, 11, 12, 13]
        System.out.println(arrayDeque);
        arrayDeque.removeLast();
        // 结果: [2, 1, 3, 11, 12]
        System.out.println(arrayDeque);
        arrayDeque.removeFirst();
        // 结果: [1, 3, 11, 12]
        System.out.println(arrayDeque);
        arrayDeque.pollFirst();
        // 结果: [3, 11, 12]
        System.out.println(arrayDeque);
        arrayDeque.pollLast();
        // 结果: [3, 11]
        System.out.println(arrayDeque);
        // offer/poll，正常的先进先出，进从尾部进，出从头部出
        arrayDeque.poll();
        // 结果: [11]
        System.out.println(arrayDeque);

        // 16、阻塞队列 提供阻塞的 put 和 take 方法，分别为队列满时阻塞生产者，队列空时阻塞消费者
        ArrayBlockingQueue<Integer> arrayBlockingQueue = new ArrayBlockingQueue<>(1);
        arrayBlockingQueue.offer(1);
        arrayBlockingQueue.offer(2);
        // 结果: [1]
        System.out.println(arrayBlockingQueue);
        arrayBlockingQueue.poll();
        arrayBlockingQueue.offer(2);
        // 队列满时阻塞生产者 结果: [2]
        System.out.println(arrayBlockingQueue);
        arrayBlockingQueue.put(1);
        // 结果: 阻塞等待
        System.out.println(arrayBlockingQueue);
        // 队列空时阻塞消费者
        arrayBlockingQueue.take();
        arrayBlockingQueue.put(3);
        // 结果: 阻塞等待
        System.out.println(arrayBlockingQueue);
    }
}
