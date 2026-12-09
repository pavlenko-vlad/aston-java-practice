package hw4;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class LiveLockDemo {
    private Lock lock1 = new ReentrantLock(true);
    private Lock lock2 = new ReentrantLock(true);
    public static void main(String [] args) {
        LiveLockDemo livelock = new LiveLockDemo();
        new Thread(livelock::operation1, "Task1").start();
        new Thread(livelock::operation2, "Task2").start();
    }

    public void operation1() {
        while (true) {
            boolean result;
            try {
                result = lock1.tryLock(1000, TimeUnit.MICROSECONDS);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            
            if (!result) {
                System.out.println("Can't acquired lock1, retry");
                continue;
            }
            
            System.out.println("lock1 acquired");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            if (lock2.tryLock()) {
                System.out.println("lock2 acquired");
            } else {
                System.out.println("cannot acquired lock2");
                lock1.unlock();
                continue;
            }

            System.out.println("executing first operation");
            break;
        }
        // lock2.unlock();
        // lock1.unlock();
    }

    public void operation2() {
        while (true) {
            boolean result;
            try {
                result = lock2.tryLock(1000, TimeUnit.MICROSECONDS);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            if (!result) {
                System.out.println("Can't acquired lock2, retry");
                continue;
            }

            System.out.println("LOCK2 acquired");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            if (lock1.tryLock()) {
                System.out.println("LOCK1 acquired");
            } else {
                System.out.println("cannot acquired lock1");
                lock2.unlock();
                continue;
            }

            System.out.println("executing second operation");
            break;
        }
        // lock1.unlock();
        // lock2.unlock();
    }
    
    
}
