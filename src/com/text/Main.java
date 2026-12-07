package com.text;


import java.util.*;


public class Main {
    private static Queue<Object> queue = new LinkedList<>();
    public static void main(String[] args) {
        new Thread(Main::add,"厨师1").start();
        new Thread(Main::add,"厨师2").start();

        new Thread(Main::take,"消费者1").start();
        new Thread(Main::take,"消费者2").start();
        new Thread(Main::take,"消费者3").start();
    }
    private  static void add(){
        while(true){
            try{
                Thread.sleep(1000);
                synchronized (queue){
                    String name=Thread.currentThread().getName();
                System.out.println(new Date()+" "+name+"出餐了！");
                queue.offer(new Object());}
                queue.notifyAll();
            }catch (InterruptedException e){
                e.printStackTrace();
            }
        }
    }
    private static void take(){
        while(true){
            try{
                synchronized (queue){
                while(queue.isEmpty()) queue.wait();
                queue.poll();
                String name=Thread.currentThread().getName();
                System.out.println(new Date()+" "+name+"出餐了！");}
                Thread.sleep(4000);
            }catch (InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}