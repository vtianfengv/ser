package com.tif.SchoolManagerServer.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.json.JSONObject;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;


import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class ChatHandler extends TextWebSocketHandler {
    // 存储用户会话：key=用户名，value=WebSocketSession
    private static final Map<String, WebSocketSession> mpSess = new ConcurrentHashMap<>();
    private static final Map<String, Set<WebSocketSession>> mpSubs = new ConcurrentHashMap<>();
    //
    private final ObjectMapper objectMapper = new ObjectMapper();

    public ChatHandler() {
        super();
    }

    //连接建立时触发
    @Override
    public void afterConnectionEstablished(WebSocketSession session)
            throws Exception {
        String sessId = session.getId();
        mpSess.put(sessId, session);

        System.out.println("客户端连接建立: " + sessId);

        // 从连接参数中获取用户名（例如：ws://localhost:8080/ws/chat?username=xxx）
        String username = getUsernameFromSession(session);
        if (username != null && !mpSess.containsKey(username)) {
            mpSess.put(username, session);
            // 广播用户加入消息
            broadcast(new Message("系统", username + "加入聊天", "join"));
        }
    }

    //连接关闭时触发
    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status)
            throws Exception {
        String sessId = session.getId();
        mpSess.remove(sessId);
        //清理该session的所有订阅
        mpSubs.values().forEach(setSubs -> setSubs.remove(sessId));

        System.out.println("客户端连接关闭: " + sessId);


        String username = getUsernameFromSession(session);
        if (username != null && mpSess.containsKey(username)) {
            mpSess.remove(username);
            // 广播用户离开消息
            broadcast(new Message("系统", null, username + "离开聊天", "leave"));
        }
    }

    //接收客户端消息
    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message)
            throws Exception {
        super.handleTextMessage(session, message);

        // 处理聊天消息逻辑
        String payload = message.getPayload();
        session.sendMessage(new TextMessage("Chat 处理器收到：" + payload));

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
                    //向客户端发布消息到主题
                    String content = json.get("content").toString();
                    Set<WebSocketSession> setSess = mpSubs.get(topic);
                    if (setSess != null) {
                        for (WebSocketSession secc : setSess) {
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


        String username = getUsernameFromSession(session);
        if (username == null) return;

        // 解析客户端发送的JSON消息
        Message receivedMsg = objectMapper.readValue(message.getPayload(), Message.class);
        receivedMsg.setFromUser(username); // 确保发送者身份正确
        receivedMsg.setTime(LocalDateTime.now());

        // 发送消息（私聊或群发）
        if (receivedMsg.getToUser() != null && userSessions.containsKey(receivedMsg.getToUser())) {
            // 私聊：发送给指定用户
            sendToUser(receivedMsg.getToUser(), receivedMsg);
            // 同时回发给发送者
            sendToUser(username, receivedMsg);
        } else {
            // 群发：发送给所有在线用户
            broadcast(receivedMsg);
        }
    }

    private void subscribe(String topic, WebSocketSession session)
            throws IOException {
        mpSubs.computeIfAbsent(topic, k -> ConcurrentHashMap.newKeySet()).add(session);
        session.sendMessage(new TextMessage("已订阅主题：" + topic));
        System.out.println("Session " + session.getId() + " 订阅了主题: " + topic);
    }

    private void unsubscribe(String topic, WebSocketSession session) {
        Set<WebSocketSession> setSubs = mpSubs.get(topic);
        if (setSubs != null) {
            setSubs.remove(session);
            System.out.println("Session " + session.getId() + " 取消订阅主题: " + topic);
        }
    }

    // 向特定主题发布消息
    public static void publishToTopic(String topic, String message) {
        Set<WebSocketSession> setSubs = mpSubs.get(topic);
        if (setSubs != null) {
            setSubs.forEach(sessId -> {
                WebSocketSession session = mpSess.get(sessId);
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

    // 从会话参数中获取用户名
    private String getUsernameFromSession(WebSocketSession session) {
        return session.getUri().getQuery().split("=")[1]; // 解析?username=xxx
    }

    // 发送消息给指定用户
    private void sendToUser(String username, Message message) throws IOException {
        WebSocketSession session = mpSess.get(username);
        if (session != null && session.isOpen()) {
            session.sendMessage(new TextMessage(objectMapper.writeValueAsString(message)));
        }
    }

    // 广播消息给所有在线用户
    private void broadcast(Message message) throws IOException {
        String jsonMsg = objectMapper.writeValueAsString(message);
        for (WebSocketSession session : mpSess.values()) {
            if (session.isOpen()) {
                session.sendMessage(new TextMessage(jsonMsg));
            }
        }
    }
}