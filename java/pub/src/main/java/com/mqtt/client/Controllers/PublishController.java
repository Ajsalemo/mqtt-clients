package com.mqtt.client.Controllers;

import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mqtt.client.Publish.PublishMessage;

@RestController
@RequestMapping("/api/publish")
public class PublishController {
    @Autowired 
    private PublishMessage publishMessage;

    @PostMapping
    public String publish() {
        String message = UUID.randomUUID().toString();
        return publishMessage.publishOutboundMessage(message);
    }
}
