package main.java.study.insight;

public class Main {
    public static void main(String[] args) {
        MyThreadPool myThreadPool = new MyThreadPool();
        myThreadPool.execute(() -> {
            for (int i = 0; i < 5; i++) {

            }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(Thread.currentThread().getName() + "is running");
        });
        System.out.println("主线程没有阻塞");
    }

}
