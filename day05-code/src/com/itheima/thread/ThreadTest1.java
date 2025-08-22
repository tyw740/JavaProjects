package com.itheima.thread;

public class ThreadTest1 {
    public static void main(String[] args) {
        TicketTask tt = new TicketTask();
        Thread t1 = new Thread(tt,"窗口1");
        Thread t2 = new Thread(tt,"窗口2");
        Thread t3 = new Thread(tt,"窗口3");

        t1.start();
        t2.start();
        t3.start();


    }
}

class TicketTask implements Runnable {

    private int ticket = 1000;

    @Override
    public void run() {

        while (true) {
            synchronized (TicketTask.class){
                if (ticket == 0) {
                    break;
                }
                System.out.println(Thread.currentThread().getName() + "卖出了第" + ticket + "号票");
                ticket--;
            }
            }


    }


}

