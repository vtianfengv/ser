package com.tif.SchoolManagerServer.publist;

import org.hibernate.collection.spi.PersistentBag;

import java.util.ArrayList;
import java.util.List;

//4. 具体发布者实现
public class demoPublisher implements Publisher {
    private List<Subscriber> lstSubs=new ArrayList<>();

    @Override
    public void subscribe(Subscriber sub) {
        lstSubs.add(sub);
    }
    @Override
    public void unsubscribe(Subscriber sub) {
        lstSubs.remove(sub);
    }
    @Override
    public void publish(eventMsg msg) {
        // 向所有订阅者推送消息
        for (Subscriber sub : lstSubs) {
            sub.onMessage(msg);
        }
    }
}