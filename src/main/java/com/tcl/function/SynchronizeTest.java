package com.tcl.function;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * @Title
 * @Description SynchronizeTest
 * @Program function
 * @Author ex_cheng1.liu
 * @Version 1.0
 * @Date 2025-08-31 14:54
 * @Copyright Copyright (c) 2025 TCL Inc. All rights reserved
 **/
public class SynchronizeTest {
    /**
     * 静态同步方法
     * 1、ReentrantLock: 可重入的互斥锁，提供了比 synchronized 更灵活的锁机制
     * 2、ReentrantReadWriteLock: 维护了一对相关的锁，一个用于只读操作，一个用于写入操作
     * 3、Semaphore（信号量）: 计数信号量，限制同时访问某资源的线程数量
     * 4、CountDownLatch（计数器）: 允许一个或多个线程等待其他线程完成一组操作
     * 5、CyclicBarrier（栅栏）: 允许一组线程互相等待，直到所有线程都到达某个屏障点
     */
    /**
     * 1、ReentrantLock: 可重入的互斥锁，提供了比 synchronized 更灵活的锁机制
     */
    public static class ReentrantLockExample {
        private final Lock lock = new ReentrantLock();
        private int count = 0;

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
            ReentrantLockExample reentrantLockExample = new ReentrantLockExample();
            Runnable task = () -> {
                for (int i = 0; i < 1000; i++) {
                    reentrantLockExample.increment();
                }
            };

            Thread thread1 = new Thread(task);
            Thread thread2 = new Thread(task);
            thread1.start();
            thread2.start();

            thread1.join();
            thread2.join();
            System.out.println("Final count: " + reentrantLockExample.getCount());
        }

    }

    /**
     * 2、ReentrantReadWriteLock: 维护了一对相关的锁，一个用于只读操作，一个用于写入操作
     */
    public static class ReentrantReadWriteLockExample {
        private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
        private int count = 0;

        public void increment() {
            lock.writeLock().lock();
            try {
                count++;
            } finally {
                lock.writeLock().unlock();
            }
        }

        public int getCount() {
            lock.readLock().lock();
            try {
                return count;
            } finally {
                lock.readLock().unlock();
            }
        }

        public static void main(String[] args) throws InterruptedException {
            ReentrantReadWriteLockExample reentrantReadWriteLockExample = new ReentrantReadWriteLockExample();
            Runnable writeTask = () -> {
                for (int i = 0; i < 1000; i++) {
                    reentrantReadWriteLockExample.increment();
                }
            };
            Runnable readTask = () -> {
                for (int i = 0; i < 1000; i++) {
                    System.out.println("Count: " + reentrantReadWriteLockExample.getCount());
                }
            };
            Thread writeThread = new Thread(writeTask);
            Thread readThread = new Thread(readTask);
            writeThread.start();
            readThread.start();

            writeThread.join();
            readThread.join();
            System.out.println("Final count: " + reentrantReadWriteLockExample.getCount());
        }
    }

    /**
     * 3、Semaphore（信号量）: 计数信号量，限制同时访问某资源的线程数量
     */
    public static class SemaphoreExample {
        private final Semaphore semaphore = new Semaphore(3);

        public void task() {
            try {
                semaphore.acquire();
                System.out.println(Thread.currentThread().getName() + " is running task.");
                // 模拟任务
                Thread.sleep(500);
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                System.out.println(Thread.currentThread().getName() + " has finished task.");
                semaphore.release();
            }
        }

        public static void main(String[] args) {
            SemaphoreExample semaphoreExample = new SemaphoreExample();
            Runnable task = semaphoreExample::task;
            for (int i = 0; i < 10; i++) {
                new Thread(task).start();
            }
        }
    }

    /**
     * 4、CountDownLatch（计数器）: 允许一个或多个线程等待其他线程完成一组操作
     */
    public static class CountDownLatchExample {
        public final CountDownLatch countDownLatch = new CountDownLatch(3);

        public void task() {
            System.out.println(Thread.currentThread().getName() + " is running task.");
            try {
                // 模拟任务
                Thread.sleep(1000);
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                countDownLatch.countDown();
                System.out.println(Thread.currentThread().getName() + " has finished task.");
            }
        }

        public static void main(String[] args) throws InterruptedException {
            CountDownLatchExample countDownLatchExample = new CountDownLatchExample();
            Runnable task = countDownLatchExample::task;
            for (int i = 0; i < 3; i++) {
                new Thread(task).start();
            }
            countDownLatchExample.countDownLatch.await();
            System.out.println("All tasks are finished.");
        }
    }

    /**
     * 5、CyclicBarrier（栅栏）: 允许一组线程互相等待，直到所有线程都到达某个屏障点
     */
    public static class CyclicBarrierExample {
        private final CyclicBarrier barrier = new CyclicBarrier(3);

        public void task() {
            try {
                System.out.println(Thread.currentThread().getName() + " is waiting at the barrier.");
                barrier.await();
                System.out.println(Thread.currentThread().getName() + " has finished task.");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public static void main(String[] args) {
            CyclicBarrierExample cyclicBarrierExample = new CyclicBarrierExample();
            Runnable task = () -> {
                cyclicBarrierExample.task();
            };
            for (int i = 0; i < 3; i++) {
                new Thread(task).start();
            }
        }
    }
}
