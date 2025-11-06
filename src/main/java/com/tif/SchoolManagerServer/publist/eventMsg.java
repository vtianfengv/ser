package com.tif.SchoolManagerServer.publist;

//1、消息实体
public class eventMsg {
    private String content;

    public eventMsg(String content) {
        this.content = content;
    }
    public String getContent() {
        return content;
    }
}