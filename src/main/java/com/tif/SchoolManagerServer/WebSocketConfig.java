package com.tif.SchoolManagerServer;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker //启用消息代理支持
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {
    // 配置消息代理（内存代理或外部代理）
    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        //WebSocketMessageBrokerConfigurer.super.configureMessageBroker(registry);

        //启用简单消息代理（内存级），客户端可订阅以 "/topic" 开头的通道
        //*registry.enableSimpleBroker("/topic");
        //客户端发送消息的前缀（服务端控制器接收路径） //// 客户端发送消息到 "/app/publish"，服务端转发到 "/topic/public" 通道
        //*registry.setApplicationDestinationPrefixes("/app");


        /*
        // 启用内存代理，客户端可订阅以 "/topic" 或 "/queue" 为前缀的目的地
        registry.enableSimpleBroker("/topic", "/queue");
        // 客户端发送消息到服务端的前缀（服务端控制器需用 @MessageMapping("/前缀/xxx") 接收）
        registry.setApplicationDestinationPrefixes("/app");
        // 配置用户私聊的前缀（如 "/user/queue/msg" 用于点对点通信）
        registry.setUserDestinationPrefix("/user");
         */
    }

    // 注册 STOMP 端点（客户端通过该 URL 建立连接）
    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        //WebSocketMessageBrokerConfigurer.super.registerStompEndpoints(registry);
        // 注册 WebSocket 端点，客户端通过此路径连接 （前端连接地址）
        // 端点 URL：/stomp-ws，支持 SockJS 降级（兼容不支持 WebSocket 的浏览器）
        registry.addEndpoint("/ws") //ws-stomp
                .setAllowedOriginPatterns("*") // 允许跨域
                .withSockJS();  //支持 SockJS（兼容不支持 WebSocket 的浏览器）
    }
}