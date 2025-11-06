package com.tif.SchoolManagerServer.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;
import org.springframework.web.socket.CloseStatus;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

//import com.alibaba.fastjson.JSONObject;

public class MessageHandler extends TextWebSocketHandler {
    // 存储所有连接的会话
    private static final Set<WebSocketSession> sessions = new CopyOnWriteArraySet<>();
    // 存储订阅关系：topic -> sessions
    static final Map<String, Set<WebSocketSession>> topicSubscribers = new ConcurrentHashMap<>();

    // 连接建立时触发
    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        sessions.add(session);
        System.out.println("新连接建立，当前连接数：" + sessions.size());
    }

    // 接收消息处理
    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        String payload = message.getPayload();
        System.out.println("收到消息：" + payload);

        // 解析消息格式：{"type":"subscribe/publish","topic":"xxx","content":"xxx"}
        ObjectMapper om=new ObjectMapper();
        // 解析为JsonNode
        JsonNode jn = om.readTree(payload);

        String type = jn.get("type").toString();
        String topic = jn.get("topic").toString();

        switch (type){
            case "subscribe":
                // 订阅主题
                topicSubscribers.computeIfAbsent(topic, k -> new CopyOnWriteArraySet<>()).add(session);
                session.sendMessage(new TextMessage("已订阅主题：" + topic));
                break;
            case "publish":
                // 发布消息到主题
                String content = jn.get("content").toString();
                Set<WebSocketSession> subscribers = topicSubscribers.get(topic);
                if (subscribers != null) {
                    for (WebSocketSession subscriber : subscribers) {
                        if (subscriber.isOpen()) {
                            subscriber.sendMessage(new TextMessage("主题[" + topic + "]：" + content));
                        }
                    }
                }
                break;
        }
    }

    // 连接关闭时触发
    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) {
        sessions.remove(session);
        // 移除该会话的所有订阅
        topicSubscribers.values().forEach(subscribers -> subscribers.remove(session));
        System.out.println("连接关闭，当前连接数：" + sessions.size());
    }
}