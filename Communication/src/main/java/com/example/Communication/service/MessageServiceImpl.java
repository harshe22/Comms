package com.example.Communication.service;

import com.caseflow.communication.dto.MessageDTO;
import com.caseflow.communication.model.Message;
import com.caseflow.communication.repository.MessageRepository;
import com.caseflow.communication.service.MessageService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
public class MessageServiceImpl implements MessageService {

    @Autowired
    private MessageRepository messageRepository;

    @Override
    public Message sendMessage(MessageDTO dto) {

        Message msg = new Message();
        msg.setCaseId(dto.getCaseId());
        msg.setSenderId(dto.getSenderId());
        msg.setReceiverId(dto.getReceiverId());
        msg.setContent(dto.getContent());
        msg.setTimestamp(LocalDateTime.now());
        msg.setEdited(false);
        msg.setDeleted(false);

        return messageRepository.save(msg);
    }

    @Override
    public List<Message> getMessages(Long caseId) {
        return messageRepository
                .findByCaseIdAndIsDeletedFalseOrderByTimestampAsc(caseId);
    }

    @Override
    public Message editMessage(Long messageId, String content, Long userId) {

        Message msg = messageRepository.findById(messageId)
                .orElseThrow(() -> new RuntimeException("Message not found"));

        if (!msg.getSenderId().equals(userId)) {
            throw new RuntimeException("Only sender can edit");
        }

        msg.setContent(content);
        msg.setEdited(true);

        return messageRepository.save(msg);
    }

    @Override
    public void deleteMessage(Long messageId, Long userId) {

        if (userId == null) {
            throw new RuntimeException("UserId is required");
        }

        Message msg = messageRepository.findById(messageId)
                .orElseThrow(() -> new RuntimeException("Message not found"));

        if (!(Objects.equals(userId, msg.getSenderId()) ||
                Objects.equals(userId, msg.getReceiverId()))) {
            throw new RuntimeException("Unauthorized");
        }

        msg.setDeleted(true);
        messageRepository.save(msg);
    }
}