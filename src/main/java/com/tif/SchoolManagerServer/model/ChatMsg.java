package com.tif.SchoolManagerServer.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ChatMsg {
    private String fromUser;    // 发送者
    private String toUser;      // 接收者（null表示群发）
    private String content;     // 消息内容
    private String type;        // 消息类型：chat/join/leave
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime time; // 时间戳

    public ChatMsg() {}

    public ChatMsg(String fromUser, String toUser, String content, String type) {
        this.fromUser = fromUser;
        this.toUser = toUser;
        this.content = content;
        this.type = type;
        this.time = LocalDateTime.now();
    }
}