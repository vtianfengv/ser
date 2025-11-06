package com.tif.SchoolManagerServer.publist;

//2. 订阅者接口（观察者）
public interface Subscriber {
    // 接收消息的方法
    void onMessage(eventMsg message);
}