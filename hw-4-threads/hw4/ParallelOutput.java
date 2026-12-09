package hw4;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ParallelOutput {
    private Lock lock = new ReentrantLock(true);

    public static void main(String[] args) {
        ParallelOutput parallelOutput = new ParallelOutput();
        new Thread(parallelOutput::print1).start();
        new Thread(parallelOutput::print2).start();
    }

    public void print1() {
        while (true) {
            lock.lock();
            System.out.println("1");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } 
            lock.unlock();
        } 
    } 

    public void print2() {
        while (true) {
            lock.lock();
            System.out.println("2");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } 
            lock.unlock();
        }
    } 
}


