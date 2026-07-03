package main.java.study.insight;

import java.util.ArrayList;
import java.util.List;

public class MyThreadPool {

    //1.线程什么时候创建
    //2.线程的runnable是什么?是否是我们提交的command
    List<Runnable> commandList = new ArrayList<>();

    Thread thread = new Thread(() ->{
        while (true){
            if (!commandList.isEmpty()){
                Runnable command = commandList.remove(0);
                command.run();
            }
        }
    });

    void execute(Runnable command) {

    }
}
