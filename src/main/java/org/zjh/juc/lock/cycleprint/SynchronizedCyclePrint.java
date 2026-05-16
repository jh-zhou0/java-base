package org.zjh.juc.lock.cycleprint;

/**
 * Synchronized 实现循环打印
 */
public class SynchronizedCyclePrint {

    private static final Object lock = new Object();
    private static int state = 0; // 0:A, 1:B, 2:C
    private static final int ROUNDS = 5;

    public static void main(String[] args) {
        new Thread(() -> print("A", 0), "A").start();
        new Thread(() -> print("B", 1), "B").start();
        new Thread(() -> print("C", 2), "C").start();
    }

    private static void print(String name, int target) {
        for (int i = 0; i < ROUNDS; i++) {
            synchronized (lock) {
                while (state != target) { // 非本线程轮次则等待
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
                System.out.print(name);
                state = (state + 1) % 3;
                lock.notifyAll(); // 唤醒所有等待线程，由while重新判断
            }
        }
    }
}
