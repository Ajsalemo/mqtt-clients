package com.mqtt.client.Config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.mqtt.client.core.Mqtt5ClientManager;

import com.hivemq.client.mqtt.mqtt5.Mqtt5Client;
import com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5Connect;

@Configuration
public class MqttClient {
    private static final Logger logger = LoggerFactory.getLogger(MqttClient.class);
    private static final String BROKER_HOST = "localhost";
    private static final int BROKER_PORT = 1883;

    @Bean
    public Mqtt5ClientManager mqttClientManager() {
        logger.info("Creating MQTT client manager for broker at {}:{}. Connecting to broker..", BROKER_HOST, BROKER_PORT);

        var config = Mqtt5Client.builder()
                .identifier("spring-boot-mqtt-client")
                .serverHost(BROKER_HOST)
                .serverPort(BROKER_PORT)
                .automaticReconnectWithDefaultConfig()
                .build()
                .getConfig();
        var manager = new Mqtt5ClientManager(config);
        manager.setMqttConnect(Mqtt5Connect.builder()
                .cleanStart(true)
                .keepAlive(60)
                .build());

        logger.info("MQTT client manager created. Connected to broker at {}:{}", BROKER_HOST, BROKER_PORT);
        return manager;
    }
}
