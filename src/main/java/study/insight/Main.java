package main.java.study.insight;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) {
        MyThreadPool myThreadPool = new MyThreadPool(2, 6, 1, TimeUnit.SECONDS, new ArrayBlockingQueue<Runnable>(5), new DisCardRejectHandle());
        for (int i = 0; i < 10; i++) {
            final int num = i;
            myThreadPool.execute(() -> {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println(Thread.currentThread().getName() + "is running" + " " + ",正在执行第" + num + "个任务");
            });
        }
        System.out.println("主线程没有阻塞");
    }
}
