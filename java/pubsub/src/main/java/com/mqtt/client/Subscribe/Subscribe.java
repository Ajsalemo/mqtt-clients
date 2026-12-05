package com.mqtt.client.Subscribe;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.dsl.IntegrationFlow;
import org.springframework.integration.mqtt.client.core.Mqtt5ClientManager;
import org.springframework.integration.mqtt.client.inbound.Mqtt5MessageDrivenChannelAdapter;

import com.hivemq.client.mqtt.datatypes.MqttQos;

@Configuration
public class Subscribe {
    private static final Logger logger = LoggerFactory.getLogger(Subscribe.class);
    private static final String TOPIC = "test";
    
    @Bean
    public IntegrationFlow mqttInbound(Mqtt5ClientManager mqttClientManager) {
        var adapter = new Mqtt5MessageDrivenChannelAdapter(mqttClientManager, TOPIC);
        adapter.setQos(MqttQos.AT_LEAST_ONCE);
        adapter.setPayloadType(String.class);
        logger.info("Subscribed to topic '{}'", TOPIC);
        return IntegrationFlow.from(adapter)
                .channel(c -> c.queue("mqttInputChannel"))
                .get();
    }
}
