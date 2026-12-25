package com.jackdaw.jucusecase.base;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/**
 * @Description 创建你线程的方式有哪些？
 * 官方说法：继承 Thread 类 和 实现 Runnable 接口
 * 本质上只有一种，Thread 类是 Java 对线程的唯一抽象
 * 还有一种形式是可以获取线程返回结果的， FutureTask
 *   构造方法传入一个 Callable,实现业务逻辑并返回结果
 *   实现 Runnable 接口，这样可以 交给Thread 执行，
 *   在内部重写了 run 方法，调用 Callable 的方法并设置结果，改状态并唤醒阻塞线程
 *   FutureTask 的 get() 方法获取结果，状态不满足调用线程就阻塞等待
 *
 * @Author Jackdaw
 *
 */
public class ThreadCreationWays {

    public static void main(String[] args) {

        //也可以直接用 Thread 类创建
        MyThread t1 = new MyThread();
        t1.start();

        // 也可用匿名类实现 Runnable，lambda 方式很难简洁
        MyTask task = new MyTask();
        Thread t2 = new Thread(task);
        t2.start();

//        Runnable task2 = () -> System.out.println("task2");



        //FutureTask 的实现方式
        FutureTask<Integer> ft = new FutureTask<>(() -> {
            System.out.println("Hello FutureTask");
            return 100;
        });
        Thread t3 = new Thread(ft);
        t3.start();
        try {
            System.out.println(ft.get());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }


        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }



    static class MyThread extends Thread {

        @Override
        public void run() {
            System.out.println("Hello Thread");
        }
    }

    static class MyTask implements Runnable {

        @Override
        public void run() {
            System.out.println("My task");
        }
    }



}
