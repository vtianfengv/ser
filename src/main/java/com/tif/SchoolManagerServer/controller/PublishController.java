package com.tif.SchoolManagerServer.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.socket.TextMessage;

import java.io.IOException;
import java.util.Map;
import java.util.Set;

@RestController
//@RequestMapping("/publish")
public class PublishController {
    @GetMapping
    public String Welcome(){
        //TestDemo();
        return "欢迎光临ws!";
    }

    // 提供HTTP接口用于测试发布消息（模拟后端主动推送）
    @PostMapping("/api/publish")
    public String publish(@RequestBody Map<String, String> param) {
        String topic = param.get("topic");
        String content = param.get("content");

        // 调用MessageHandler的发布逻辑（实际项目中建议用事件驱动）
        MessageHandler.topicSubscribers.getOrDefault(topic, Set.of()).forEach(session -> {
            try {
                session.sendMessage(new TextMessage("主题[" + topic + "]：" + content));
            } catch (IOException e) {
                e.printStackTrace();
            }
        });
        return "消息已发布到主题：" + topic;
    }
}