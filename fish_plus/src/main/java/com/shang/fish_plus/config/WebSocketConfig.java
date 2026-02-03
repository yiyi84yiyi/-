package com.shang.fish_plus.config;

import com.shang.fish_plus.websocket.ArmMotorWebSocketHandler;
import com.shang.fish_plus.websocket.CarStatusWebSocketHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

    @Bean
    public CarStatusWebSocketHandler carStatusWebSocketHandler() {
        return new CarStatusWebSocketHandler();
    }

    @Bean
    public ArmMotorWebSocketHandler armMotorWebSocketHandler() {
        return new ArmMotorWebSocketHandler();
    }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(carStatusWebSocketHandler(), "/ws/carStatus").setAllowedOrigins("*");
        registry.addHandler(armMotorWebSocketHandler(), "/ws/arm-motor-auto-push").setAllowedOrigins("*");
    }
}