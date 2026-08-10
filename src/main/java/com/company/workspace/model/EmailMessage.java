package com.company.workspace.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "email_messages")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmailMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long senderId;
    @Column(nullable = false)
    private String senderName;
    @Column(nullable = false)
    private String senderEmail;

    private Long receiverId;
    @Column(nullable = false)
    private String receiverName;
    @Column(nullable = false)
    private String receiverEmail;

    @Column(nullable = false)
    private String subject;

    @Column(length = 4000, nullable = false)
    private String body;

    @Builder.Default
    private Boolean isRead = false;
    
    @Builder.Default
    private LocalDateTime sentAt = LocalDateTime.now();

    public EmailMessage(Long senderId, String senderName, String senderEmail, Long receiverId, String receiverName, String receiverEmail, String subject, String body) {
        this.senderId = senderId;
        this.senderName = senderName;
        this.senderEmail = senderEmail;
        this.receiverId = receiverId;
        this.receiverName = receiverName;
        this.receiverEmail = receiverEmail;
        this.subject = subject;
        this.body = body;
        this.isRead = false;
        this.sentAt = LocalDateTime.now();
    }

    @PrePersist
    public void prePersist() {
        if (this.sentAt == null) {
            this.sentAt = LocalDateTime.now();
        }
        if (this.isRead == null) {
            this.isRead = false;
        }
    }
}
