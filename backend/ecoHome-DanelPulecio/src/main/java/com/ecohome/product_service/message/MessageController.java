package com.ecohome.product_service.message;

import com.ecohome.product_service.message.dto.MessageResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/messages")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class MessageController {

    private final MessageRepository repository;

    @GetMapping("/history")
    public List<MessageResponseDTO> history() {

        return repository.findTop10ByOrderByCreatedAtDesc()
                .stream()
                .map(message -> MessageResponseDTO.builder()
                        .sender(message.getUser().getUsername())
                        .content(message.getContent())
                        .createdAt(message.getCreatedAt())
                        .build())
                .toList();
    }
}
