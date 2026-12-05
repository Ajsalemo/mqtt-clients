package com.mqtt.client.Subscribe;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import com.mqtt.client.Config.MqttClient;

@Component
public class Susbscribe implements ApplicationRunner {
    private static final String TOPIC = "test";
    private static final Logger logger = LoggerFactory.getLogger(Susbscribe.class);
    @Autowired
    private MqttClient mqttClient;

    public String subscribeInboundMessage() {
        var subscriber = mqttClient.mqttClientManager()[0];
        logger.info("Subscribing to topic '{}'", TOPIC);
        subscriber.toAsync().subscribeWith()
                .topicFilter(TOPIC)
                .callback(publish -> {
                    logger.info("Received message on topic {}: {}", TOPIC, new String(publish.getPayloadAsBytes()));
                })
                .send()
                .join();
        logger.info("Subscribed to topic '{}'", TOPIC);
        return "Message subscribed";
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        subscribeInboundMessage();
    }
}
