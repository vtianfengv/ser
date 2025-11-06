package com.tif.SchoolManagerServer.publist;

//5. 具体订阅者实现1
public class demoSubscriberA implements Subscriber{
    @Override
    public void onMessage(eventMsg msg) {
        System.out.println("SubscriberA 收到消息: " + msg.getContent());
    }
}