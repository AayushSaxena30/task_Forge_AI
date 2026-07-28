package com.company.workspace.repository;

import com.company.workspace.model.EmailMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmailMessageRepository extends JpaRepository<EmailMessage, Long> {
    List<EmailMessage> findByReceiverIdOrderBySentAtDesc(Long receiverId);
    List<EmailMessage> findBySenderIdOrderBySentAtDesc(Long senderId);
    List<EmailMessage> findByReceiverEmailOrderBySentAtDesc(String receiverEmail);
}
