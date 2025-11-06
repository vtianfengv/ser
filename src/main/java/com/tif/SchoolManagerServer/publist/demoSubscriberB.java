package com.tif.SchoolManagerServer.publist;

// 6. 具体订阅者实现2
public class demoSubscriberB implements Subscriber{
    @Override
    public void onMessage(eventMsg msg) {
        System.out.println("SubscriberB 收到消息: " + msg.getContent());
    }
}