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
import java.util.concurrent.CopyOnWriteArraySet;

@Component
public class NotifyHandler extends TextWebSocketHandler {
    private static final Map<String, WebSocketSession> mpSess = new ConcurrentHashMap<>();
    private static final Map<String, Set<WebSocketSession>> mpSubs = new ConcurrentHashMap<>();

    public NotifyHandler() {
        super();
    }

    //连接成功后调用
    @Override
    public void afterConnectionEstablished(WebSocketSession session)
            throws Exception {
        String sessId = session.getId();
        mpSess.put(sessId, session);

        System.out.println("客户端连接建立: " + sessId);
    }

    //关闭后调用
    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status)
            throws Exception {
        String sessId = session.getId();
        mpSess.remove(sessId);
        //清理该session的所有订阅
        mpSubs.values().forEach(setSubs -> setSubs.remove(sessId));

        System.out.println("客户端连接关闭: " + sessId);
    }

    //处理客户端发送的文本消息
    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message)
            throws Exception {
        super.handleTextMessage(session, message);

        // 处理聊天消息逻辑
        String payload = message.getPayload();
        session.sendMessage(new TextMessage("Notify 处理器收到：" + payload));

        try {
            JSONObject json = new JSONObject(payload);
            String type = json.getString("type");
            String topic = json.getString("topic");

            switch (type) {
                case "subscribe":
                    subscribe(topic, session);
                    break;
                case "unsubscribe":
                    unsubscribe(topic, session);
                    break;
                case "publish":
                    //客户端发布消息（如果需要）
                    String content = json.get("content").toString();
                    Set<WebSocketSession> setSecc = mpSubs.get(topic);
                    if (setSecc != null) {
                        for (WebSocketSession secc : setSecc) {
                            if (secc.isOpen()) {
                                secc.sendMessage(new TextMessage("主题[" + topic + "]：" + content));
                            }
                        }
                    }
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void subscribe(String topic, WebSocketSession session) {
        mpSubs.computeIfAbsent(topic, k -> ConcurrentHashMap.newKeySet()).add(session);
        System.out.println("Session " + session.getId() + " 订阅了主题: " + topic);
    }

    private void unsubscribe(String topic, WebSocketSession session) {
        Set<WebSocketSession> setSubs = mpSubs.get(topic);
        if (setSubs != null) {
            setSubs.remove(session);
            System.out.println("Session " + session.getId() + " 取消订阅主题: " + topic);
        }
    }
}