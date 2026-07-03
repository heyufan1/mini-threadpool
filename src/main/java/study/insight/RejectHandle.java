package main.java.study.insight;

public interface RejectHandle {
    void reject(Runnable rejectCommand,MyThreadPool myThreadPool);
}
