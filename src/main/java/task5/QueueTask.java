package task5;

import java.util.Queue;

public class QueueTask implements Task
{
    private Queue queue;
    private volatile boolean running;
    private Thread processThread;
    public QueueTask(Queue queue){
        this.queue=queue;
    }
    @Override
    public void start()
    {
        if(queue==null){
            System.out.println("Невозможно начать обработку");
        }
        else{
            running=true;
            processThread=new Thread(this::process);
            processThread.start();
            System.out.println("Начало обработки");
        }

    }

    @Override
    public void stop()
    {
        running=false;
        System.out.println("Обработка остановлена");


    }
    public void process()
    {
        while(!queue.isEmpty() && running){
            System.out.println(queue.remove());
            try
            {
                Thread.sleep(1000);
            } catch (InterruptedException e)
            {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

}
