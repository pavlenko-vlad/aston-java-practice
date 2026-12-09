package hw4;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class DeadLockDemo {
    private Lock lock1 = new ReentrantLock(true);
    private Lock lock2 = new ReentrantLock(true);
    public static void main(String [] args) {
        DeadLockDemo deadlock = new DeadLockDemo();
        new Thread(deadlock::operation1, "Task1").start();
        new Thread(deadlock::operation2, "Task2").start();
    }

    public void operation1() {
        lock1.lock();
        System.out.println("lock1 acquired");
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }


        lock2.lock();
        System.out.println("lock2 acquired");
    }

    public void operation2() {
        lock2.lock();
        System.out.println("LOCK2 ACQUIRED");
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        lock1.lock();
        System.out.println("LOCK1 ACQUIRED");
    }
    
}
