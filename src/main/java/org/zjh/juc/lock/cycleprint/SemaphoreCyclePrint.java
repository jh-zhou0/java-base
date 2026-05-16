package org.zjh.juc.lock.cycleprint;

import java.util.concurrent.Semaphore;

/**
 * Semaphore 实现循环打印
 */
public class SemaphoreCyclePrint {

    private static final Semaphore semA = new Semaphore(1); // A先执行
    private static final Semaphore semB = new Semaphore(0);
    private static final Semaphore semC = new Semaphore(0);
    private static final int ROUNDS = 5; // 打印轮数

    public static void main(String[] args) {
        new Thread(() -> print("A", semA, semB), "Thread-A").start();
        new Thread(() -> print("B", semB, semC), "Thread-B").start();
        new Thread(() -> print("C", semC, semA), "Thread-C").start();
    }

    private static void print(String name, Semaphore current, Semaphore next) {
        for (int i = 0; i < ROUNDS; i++) {
            try {
                current.acquire(); // 获取自己的许可
                System.out.print(name);
                next.release(); // 释放下一个线程的许可
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
