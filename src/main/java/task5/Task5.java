package task5;

import java.util.LinkedList;
import java.util.Queue;

public class Task5
{
    public static void main(String [] args) throws InterruptedException
    {
        Queue<Integer> queue=new LinkedList<>();
        Task task=new QueueTask(queue);
        for(int i=0;i<20;i++){
            queue.add(i);
        }
        task.start();
        Thread.sleep(10000);
        task.stop();
    }
}
