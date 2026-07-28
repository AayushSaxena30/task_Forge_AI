package com.company.workspace.controller;

import com.company.workspace.model.EmailMessage;
import com.company.workspace.model.Notification;
import com.company.workspace.repository.EmailMessageRepository;
import com.company.workspace.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/comm")
@CrossOrigin(origins = "*")
public class CommunicationController {

    @Autowired
    private EmailMessageRepository emailRepository;

    @Autowired
    private NotificationRepository notificationRepository;

    @GetMapping("/emails/inbox/{employeeId}")
    public List<EmailMessage> getInbox(@PathVariable Long employeeId) {
        return emailRepository.findByReceiverIdOrderBySentAtDesc(employeeId);
    }

    @GetMapping("/emails/sent/{employeeId}")
    public List<EmailMessage> getSent(@PathVariable Long employeeId) {
        return emailRepository.findBySenderIdOrderBySentAtDesc(employeeId);
    }

    @PostMapping("/emails/send")
    public EmailMessage sendEmail(@RequestBody EmailMessage email) {
        return emailRepository.save(email);
    }

    @GetMapping("/notifications/{employeeId}")
    public List<Notification> getNotifications(@PathVariable Long employeeId) {
        return notificationRepository.findByEmployeeIdOrderByCreatedAtDesc(employeeId);
    }

    @PostMapping("/notifications")
    public Notification createNotification(@RequestBody Notification notification) {
        return notificationRepository.save(notification);
    }

    @PostMapping("/video/create-room")
    public Map<String, Object> createVideoRoom(@RequestBody Map<String, String> payload) {
        String roomName = payload.getOrDefault("roomName", "Enterprise Standup & Review");
        String hostName = payload.getOrDefault("hostName", "Aarav Sharma");

        Map<String, Object> response = new HashMap<>();
        response.put("roomId", "ROOM-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        response.put("roomName", roomName);
        response.put("hostName", hostName);
        response.put("status", "ACTIVE");
        response.put("joinUrl", "/video-room?id=" + response.get("roomId"));
        response.put("participantsCount", 4);
        return response;
    }
}
