package com.mqtt.client.Publish;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;

import com.mqtt.client.Config.MqttClient;

@Configuration
public class PublishMessage {
    private static final String TOPIC = "test";
    private static final Logger logger = LoggerFactory.getLogger(PublishMessage.class);
    @Autowired
    private MqttClient mqttClient;

    public String publishOutboundMessage(String message) {
        var publisher = mqttClient.mqttClientManager()[1];
        logger.info("Publishing message to topic '{}' with message: '{}'", TOPIC, message);
        publisher.toBlocking().publishWith()
                .topic(TOPIC)
                .payload(message.getBytes())
                .send();
        logger.info("Published message to topic '{}' with message: '{}'", TOPIC, message);
        return "Message published";
    }
}
