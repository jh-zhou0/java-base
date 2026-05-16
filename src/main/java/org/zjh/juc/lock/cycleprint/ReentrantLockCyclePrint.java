package org.zjh.juc.lock.cycleprint;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 * ReentrantLock 实现循环打印
 */
public class ReentrantLockCyclePrint {

    private static final ReentrantLock lock = new ReentrantLock();
    private static final Condition condA = lock.newCondition();
    private static final Condition condB = lock.newCondition();
    private static final Condition condC = lock.newCondition();
    private static int state = 0; // 0:A, 1:B, 2:C
    private static final int ROUNDS = 5;

    public static void main(String[] args) {
        new Thread(() -> print("A", 0, condA, condB), "A").start();
        new Thread(() -> print("B", 1, condB, condC), "B").start();
        new Thread(() -> print("C", 2, condC, condA), "C").start();
    }

    private static void print(String name, int target, Condition current, Condition next) {
        for (int i = 0; i < ROUNDS; i++) {
            lock.lock();
            try {
                while (state != target) { // 必须用 while 防止虚假唤醒
                    current.await();
                }
                System.out.print(name);
                state = (state + 1) % 3;
                next.signal(); // 精准唤醒下一个
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            } finally {
                lock.unlock();
            }
        }
    }
}
