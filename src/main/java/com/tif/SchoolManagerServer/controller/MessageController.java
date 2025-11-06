package com.tif.SchoolManagerServer.controller;

import com.tif.SchoolManagerServer.handler.*;

import org.json.JSONObject;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class MessageController {
    @PostMapping("/publish")
    public ResponseEntity<Map<String, Object>> publishMessage(@RequestBody PublishRequest request) {
        try {
            JSONObject message = new JSONObject();
            message.put("topic", request.getTopic());
            message.put("data", request.getData());
            message.put("timestamp", System.currentTimeMillis());
            message.put("type", "publish");
            System.out.println("连接了");

            PublishSubscribe.publishToTopic(request.getTopic(), message.toString());

            Map<String, Object> response = new HashMap<>();
            response.put("code", 200);
            response.put("message", "消息发布成功");
            response.put("topic", request.getTopic());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("code", 500);
            response.put("message", "消息发布失败: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    @GetMapping("/topics")
    public ResponseEntity<Map<String, Object>> getTopics() {
        // 这里可以返回可用的主题列表
        Map<String, Object> response = new HashMap<>();
        response.put("code", 200);
        response.put("topics", Arrays.asList("news", "sports", "weather", "notifications"));
        return ResponseEntity.ok(response);
    }
}

class PublishRequest {
    private String topic;
    private Object data;

    // getters and setters
    public String getTopic() { return topic; }
    public void setTopic(String topic) { this.topic = topic; }
    public Object getData() { return data; }
    public void setData(Object data) { this.data = data; }
}
