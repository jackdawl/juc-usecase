package com.jackdaw.jucusecase.base;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @Description stop 方法不管线程是否执行完成直接释放CPU资源，导致线程不安全，已被弃用。
 * 中断机制：线程通过检查中断标志位是否为 True 来进行响应
 * 相关方法：
 * interrupt()  实例方法  设置中断标志位为 True
 * isInterrupted()  实例方法  查询中断标志位为   不会清除标志位
 * interrupted()  静态方法  查询中断标志位为   查询后清除标志位 一般不用该方法，除非需要清除标志位
 * 当线程阻塞时（调用 sleep() join() wait()）方法调用处抛出 InterruptedException异常，
 * 并且在抛出异常后会立即将线程的中断标示位清除，即重新设置为false。(坑点)
 * <p>
 * 注意：处于死锁状态的线程无法被中断
 * @Author Jackdaw
 *
 */
public class StopThread {

    private static final Logger log = LoggerFactory.getLogger(StopThread.class);

    public static void main(String[] args) throws InterruptedException {
//        StopThread.interruptThread();
        StopThread.interruptBlockedThread();
    }


    public static void interruptThread() throws InterruptedException {
        Thread t1 = new Thread(() -> {
            while (true) {
                Thread current = Thread.currentThread();
                if (current.isInterrupted()) {
                    log.info("线程中断状态：{}", current.isInterrupted());
                    break;
                }
            }
        }, "t1");
        t1.start();

        //中断线程t1
        t1.interrupt();

        log.info("线程中断状态：{}", t1.isInterrupted());
    }

    public static void interruptBlockedThread() {
        Thread t2 = new Thread(() -> {

            while (!Thread.currentThread().isInterrupted()) {

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();

                    //如果该线程需要继续执行代码，或者调用链上层需要知道“被中断过”，就应该恢复中断标志
                    Thread.currentThread().interrupt();
                    // 恢复标志位后，不用break ，while 能知道被中断，跳出循环
//                    break;

                }
                log.info("线程执行中。。。");
            }
        }, "t2");
        t2.start();

        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);

        }

        //中断线程t1
        t2.interrupt();

        //可以看到阻塞时中断线程，抛出异常后中断标志被清除
        log.info("线程中断状态：{}", t2.isInterrupted());
    }


}
