package main.java.study.insight;

public class ThrowRejectHandle implements RejectHandle{
    @Override
    public void reject(Runnable rejectCommand, MyThreadPool myThreadPool) {
        System.out.println("这个任务被拒绝了");
    }
}
