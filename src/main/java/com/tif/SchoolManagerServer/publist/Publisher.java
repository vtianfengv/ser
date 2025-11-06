package com.tif.SchoolManagerServer.publist;

//3、发布者接口（主题）
public interface Publisher {
    //订阅
    void subscribe(Subscriber subscriber);
    //取消订阅
    void unsubscribe(Subscriber subscriber);
    //发布消息
    void publish(eventMsg message);
}