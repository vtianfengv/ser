package com.tif.SchoolManagerServer;

import com.tif.SchoolManagerServer.handler.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

@Configuration
@EnableWebSocket
public class TextWebSocketConfig implements WebSocketConfigurer { //使用TextWebSocketHandler，前面的MessageHandler
    // 注入自定义的处理器（Spring 自动管理） WebSocket 处理器（处理消息收发逻辑）
    @Autowired
    private ChatHandler chatHandler;

    @Autowired
    private NotifyHandler notifyHandler;

    public TextWebSocketConfig() {
    }

    // 注册原生 WebSocket 端点
    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        // 映射路径 /ws/chat 到 ChatWebSocketHandler
        registry.addHandler(chatHandler, "/ws/chat") //添加处理器,入口 (new chatHandler())
                //.addInterceptors(new ChatHandler()) //拦截器
                .setAllowedOrigins("*"); // 允许跨域（生产环境需限制来源）

        // 映射路径 /ws/notify 到 NotifyWebSocketHandler
        registry.addHandler(notifyHandler, "/ws/notify")
                .setAllowedOrigins("*");
    }
}