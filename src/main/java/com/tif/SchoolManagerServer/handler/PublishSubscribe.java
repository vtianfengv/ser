package com.tif.SchoolManagerServer.handler;

import org.json.JSONObject;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class PublishSubscribe extends TextWebSocketHandler {
    private static final Map<String, WebSocketSession> sessions = new ConcurrentHashMap<>();
    private static final Map<String, Set<String>> topicSubscribers = new ConcurrentHashMap<>();

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        String sessionId = session.getId();
        sessions.put(sessionId, session);
        System.out.println("客户端连接建立: " + sessionId);
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        String sessionId = session.getId();
        sessions.remove(sessionId);
        // 清理该session的所有订阅
        topicSubscribers.values().forEach(subscribers -> subscribers.remove(sessionId));
        System.out.println("客户端连接关闭: " + sessionId);
    }

    // 接收客户端发送的文本消息
    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        String payload = message.getPayload();
        System.out.println("收到消息: " + payload);

        try {
            JSONObject json = new JSONObject(payload);
            String type = json.getString("type");
            String sessionId = session.getId();

            switch (type) {
                case "subscribe":
                    String topic = json.getString("topic");
                    subscribe(topic, sessionId);
                    break;
                case "unsubscribe":
                    String unsubTopic = json.getString("topic");
                    unsubscribe(unsubTopic, sessionId);
                    break;
                case "publish":
                    // 客户端发布消息（如果需要）
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void subscribe(String topic, String sessionId) {
        topicSubscribers.computeIfAbsent(topic, k -> ConcurrentHashMap.newKeySet()).add(sessionId);
        System.out.println("Session " + sessionId + " 订阅了主题: " + topic);
    }

    private void unsubscribe(String topic, String sessionId) {
        Set<String> subscribers = topicSubscribers.get(topic);
        if (subscribers != null) {
            subscribers.remove(sessionId);
            System.out.println("Session " + sessionId + " 取消订阅主题: " + topic);
        }
    }

    // 向特定主题发布消息
    public static void publishToTopic(String topic, String message) {
        Set<String> subscribers = topicSubscribers.get(topic);
        if (subscribers != null) {
            subscribers.forEach(sessionId -> {
                WebSocketSession session = sessions.get(sessionId);
                if (session != null && session.isOpen()) {
                    try {
                        session.sendMessage(new TextMessage(message));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }
}