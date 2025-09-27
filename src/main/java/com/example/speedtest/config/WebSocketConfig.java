package com.example.speedtest.config;

import com.example.speedtest.handler.SpeedWebSocketHandler;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

    private final SpeedWebSocketHandler speedWebSocketHandler;

    public WebSocketConfig(SpeedWebSocketHandler speedWebSocketHandler) {
        this.speedWebSocketHandler = speedWebSocketHandler;
    }


    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(speedWebSocketHandler, "/ws/ping").setAllowedOrigins("*");
    }
}
