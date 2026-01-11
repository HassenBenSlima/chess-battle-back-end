package com.chess_battle.game.component;

import com.chess_battle.game.services.OnlineUserService;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.Message;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionConnectEvent;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

@Component
public class WebSocketPresenceListener {

    private final OnlineUserService onlineUserService;
    private final SimpMessagingTemplate messagingTemplate;

    public WebSocketPresenceListener(OnlineUserService service, SimpMessagingTemplate template){
        this.onlineUserService = service;
        this.messagingTemplate = template;
    }

    @EventListener
    public void handleConnect(SessionConnectEvent event){
        String user = getUser(event.getMessage());
        onlineUserService.add(user);
        broadcast();
    }

    @EventListener
    public void handleDisconnect(SessionDisconnectEvent event){
        String user = getUser(event.getMessage());
        onlineUserService.remove(user);
        broadcast();
    }

    private void broadcast(){
        messagingTemplate.convertAndSend("/topic/users", onlineUserService.getAll());
    }

    private String getUser(Message<?> message){
        StompHeaderAccessor acc = StompHeaderAccessor.wrap(message);
        return acc.getFirstNativeHeader("user");
    }
}
