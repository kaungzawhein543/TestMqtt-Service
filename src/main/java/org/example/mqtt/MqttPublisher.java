package org.example.mqtt;

import org.eclipse.paho.client.mqttv3.*;

public class MqttPublisher {
    public static void main(String[] args) {
        String broker = "tcp://127.0.0.1:1883";
        String clientId = "JavaSamplePublisher";
        String topic = "myHome/sensor1";
        String content = "Hello from Java!";

        try (MqttClient client = new MqttClient(broker, clientId)) {
            client.connect();

            MqttMessage message = new MqttMessage(content.getBytes());
             message.setQos(0);

             client.publish(topic, message);
            System.out.println("Message published: "+ content);

            client.disconnect();
        } catch (MqttException e) {
            e.printStackTrace();
        }
    }
}
