package com.example.Communication.service;

import com.example.Communication.dto.MessageDTO;
import com.example.Communication.model.Message;

import java.util.List;

public interface MessageService {

    Message sendMessage(MessageDTO dto);

    List<Message> getMessages(Long caseId);

    Message editMessage(Long messageId, String content, Long userId);

    void deleteMessage(Long messageId, Long userId);
}