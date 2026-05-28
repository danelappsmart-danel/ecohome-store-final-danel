package com.ecohome.product_service.message;

import com.ecohome.product_service.message.dto.ChatMessage;
import com.ecohome.product_service.user.UserEntity;
import com.ecohome.product_service.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.security.Principal;
import java.time.LocalDateTime;

@Controller
@RequiredArgsConstructor
public class ChatController {
    private final SimpMessagingTemplate messagingTemplate;
    private final MessageRepository messageRepository;
    private final UserRepository userRepo;

    @MessageMapping("/sendMessage")
    public void sendMessage(ChatMessage message, Principal principal) {

        String email = principal.getName();
        System.out.println(email);
        UserEntity user = userRepo.findByEmail(email).orElseThrow();

        MessageEntity entity = MessageEntity.builder()
                .user(user)
                .content(message.getContent())
                .createdAt(LocalDateTime.now())
                .build();

        messageRepository.save(entity);

        ChatMessage response = ChatMessage.builder()
                .sender(user.getUsername())
                .content(message.getContent())
                .build();
        messagingTemplate.convertAndSend(
                "/topic/messages",
                response
        );

        System.out.println("Mensaje enviado: " + message.getContent());
    }
}
