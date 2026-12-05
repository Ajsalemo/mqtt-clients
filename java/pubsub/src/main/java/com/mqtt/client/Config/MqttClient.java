package com.mqtt.client.Config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient;
import com.hivemq.client.mqtt.mqtt5.Mqtt5BlockingClient;
import com.hivemq.client.mqtt.mqtt5.Mqtt5Client;

@Configuration
public class MqttClient {
    private static final Logger logger = LoggerFactory.getLogger(MqttClient.class);
    private static final String BROKER_HOST = "localhost";
    private static final int BROKER_PORT = 1883;

    @Bean
    public Mqtt5Client[] mqttClientManager() {
        logger.info("Creating MQTT client manager for broker at '{}:{}''. Connecting to broker..", BROKER_HOST,
                BROKER_PORT);
        Mqtt5AsyncClient subscriberClient = Mqtt5Client.builder()
                .identifier("java-async-pubsub-mqtt-client")
                .serverHost(BROKER_HOST)
                .serverPort(BROKER_PORT)
                .buildAsync();

        Mqtt5BlockingClient publisherClient = Mqtt5Client.builder()
                .identifier("java-sync-pubsub-mqtt-client")
                .serverHost(BROKER_HOST)
                .serverPort(BROKER_PORT)
                .buildBlocking();

        subscriberClient.connect()
                .join();
        logger.info("Connected subscriber client to broker at '{}:{}'", BROKER_HOST, BROKER_PORT);
        publisherClient.connect();
        logger.info("Connected publisher client to broker at '{}:{}'", BROKER_HOST, BROKER_PORT);

        return new Mqtt5Client[] { subscriberClient, publisherClient };
    }
}
