package com.tcl.function;

import org.apache.tomcat.util.threads.ThreadPoolExecutor;

import java.util.concurrent.*;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * @Title
 * @Description ThreadTest
 * @Program function
 * @Author ex_cheng1.liu
 * @Version 1.0
 * @Date 2025-08-31 14:51
 * @Copyright Copyright (c) 2025 TCL Inc. All rights reserved
 **/
public class ThreadTest {
    /**
     * 线程
     * 1. 基础Thread类
     * 2. 实现Runnable接口
     * 3. 实现Callable接口
     * 4. 线程池方式
     * 5、线程同步-synchronized关键字
     * 6、线程同步-ReentrantLock
     * 7、线程通信 wait()和notify()
     */
    // 1、基础Thread类
    static class MyThread extends Thread {

        @Override
        public void run() {
            System.out.println("Thread is running: " + Thread.currentThread().getName());
        }

        public static void main(String[] args) {
            MyThread thread1 = new MyThread();
            MyThread thread2 = new MyThread();
            // 启动线程1 结果: Thread is running: Thread-0
            thread1.start();
            // 启动线程2 结果: Thread is running: Thread-1
            thread2.start();
        }
    }

    // 2、实现Runnable接口
    static class MyRunnable implements Runnable {

        @Override
        public void run() {
            System.out.println("Thread is running: " + Thread.currentThread().getName());
        }

        public static void main(String[] args) {
            Thread thread1 = new Thread(new MyRunnable());
            Thread thread2 = new Thread(new MyRunnable());
            // 使用Lambda表达式简化Runnable的实现
            Thread thread3 = new Thread(() -> System.out.println("Thread is running: " + Thread.currentThread().getName()));
            // 启动线程1 结果: Thread is running: Thread-0
            thread1.start();
            // 启动线程2 结果: Thread is running: Thread-1
            thread2.start();
            // 启动线程3 结果: Thread is running: Thread-2
            thread3.start();
        }
    }

    // 3、实现Callable接口
    static class MyCallable implements Callable<String> {

        @Override
        public String call() throws Exception {
            System.out.println("Thread is running: " + Thread.currentThread().getName());
            return Thread.currentThread().getName();
        }

        public static void main(String[] args) throws ExecutionException, InterruptedException {
            MyCallable myCallable = new MyCallable();
            // FutureTask实现了RunnableFuture接口，而RunnableFuture接口同时继承了Runnable接口和Future接口
            FutureTask<String> futureTask = new FutureTask<>(myCallable);
            Thread thread = new Thread(futureTask);
            // 启动线程 结果: Thread is running: Thread-0
            thread.start();
            // 结果: Thread-0
            System.out.println(futureTask.get());
        }
    }

    // 4、线程池方式
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(4,
                4,
                60,
                TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(20000),
                new ThreadPoolExecutor.CallerRunsPolicy());

        Runnable task1 = () -> System.out.println("task1 is running: " + Thread.currentThread().getName());
        Runnable task2 = () -> System.out.println("task2 is running: " + Thread.currentThread().getName());
        Callable<String> task3 = () -> {
            System.out.println("task3 is running: " + Thread.currentThread().getName());
            return Thread.currentThread().getName();
        };

        // Runnable无返回值，异常处理简单；Callable有返回值，异常处理更加灵活，使用submit()提交，返回一个Future对象，用于获取任务的结果

        // 提交任务1 结果: task1 is running: pool-1-thread-1
        threadPoolExecutor.execute(task1);
        // 提交任务2 结果: task2 is running: pool-1-thread-2
        threadPoolExecutor.submit(task2);
        // 提交任务3 结果: task3 is running: pool-1-thread-3
        Future<String> submit = threadPoolExecutor.submit(task3);
        // 结果: pool-1-thread-3
        System.out.println(submit.get());
    }

    /**
     * 5、线程同步-synchronized关键字
     */
    static class SynchronizedCounter {
        private int count = 0;

        public synchronized void increment() {
            count++;
        }

        public synchronized int getCount() {
            return count;
        }

        public static void main(String[] args) throws InterruptedException {
            SynchronizedCounter synchronizedCounter = new SynchronizedCounter();
            Runnable task = () -> {
                for (int i = 0; i < 1000; i++) {
                    synchronizedCounter.increment();
                }
            };
            Thread thread1 = new Thread(task);
            Thread thread2 = new Thread(task);
            thread1.start();
            thread2.start();

            thread1.join();
            thread2.join();
            System.out.println("final count: " + synchronizedCounter.getCount());
        }
    }

    /**
     * 6、线程同步-ReentrantLock
     */
    static class ReentrantLockCounter {
        private int count = 0;
        private final Lock lock = new ReentrantLock();

        public void increment() {
            lock.lock();
            try {
                count++;
            } finally {
                lock.unlock();
            }
        }

        public int getCount() {
            return count;
        }

        public static void main(String[] args) throws InterruptedException {
            ReentrantLockCounter reentrantLockCounter = new ReentrantLockCounter();
            Runnable task = () -> {
                for (int i = 0; i < 1000; i++) {
                    reentrantLockCounter.increment();
                }
            };
            Thread thread1 = new Thread(task);
            Thread thread2 = new Thread(task);
            thread1.start();
            thread2.start();

            thread1.join();
            thread2.join();
            System.out.println("final count: " + reentrantLockCounter.getCount());

        }
    }

    /**
     * 7、线程通信 wait()和notify()
     */
    static class ProducerConsumer {
        // 存储共享数据的变量
        private int value;
        // 标记数据是否可用
        private boolean available = false;

        // 生产者调用此方法存入数据
        public synchronized void put(int value) throws InterruptedException {
            // 如果数据已存在，则等待
            while (available) {
                // 线程等待，直到数据被消费
                wait();
            }
            // 存储新的数据
            this.value = value;
            // 标记数据为可用
            this.available = true;
            // 通知其他等待线程
            notify();
        }

        // 消费者调用此方法获取数据
        public synchronized int get() throws InterruptedException {
            // 如果没有数据，则等待
            while (!available) {
                // 线程等待，直到数据被生产
                wait();
            }
            // 标记数据为不可用
            this.available = false;
            // 通知其他等待线程
            notify();
            // 返回数据
            return value;
        }

        public static void main(String[] args) {
            // 创建生产者消费者模型
            ProducerConsumer producerConsumer = new ProducerConsumer();
            // 创建生产者线程任务
            Runnable producer = () -> {
                for (int i = 0; i < 10; i++) {
                    try {
                        producerConsumer.put(i);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    System.out.println("Produced: " + i + " at " + System.currentTimeMillis());
                }
            };
            // 创建消费者线程任务
            Runnable consumer = () -> {
                for (int i = 0; i < 10; i++) {
                    int value = 0;
                    try {
                        value = producerConsumer.get();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    System.out.println("Consumed: " + value + " at " + System.currentTimeMillis());
                }
            };
            // 创建和启动生产者线程
            Thread producerThread = new Thread(producer);
            Thread consumerThread = new Thread(consumer);
            // 创建和启动消费者线程
            producerThread.start();
            consumerThread.start();
        }
    }
}
