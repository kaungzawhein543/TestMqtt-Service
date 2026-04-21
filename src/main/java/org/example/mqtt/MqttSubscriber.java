package org.example.mqtt;

import org.eclipse.paho.client.mqttv3.*;

public class MqttSubscriber {
    public static void main(String[] args)  {
        String broker = "tcp://127.0.0.1:1883";
        String clientId = "JavaSampleSubscriber";
        String topic = "myHome/sensor1";

        try(MqttClient client = new MqttClient(broker, clientId);) {

            client.setCallback(new MqttCallback() {
                @Override
                public void connectionLost(Throwable throwable) {
                    System.out.println("Connection lost");
                }

                @Override
                public void messageArrived(String s, MqttMessage mqttMessage) throws Exception {
                    System.out.println("Topic " + topic);
                    System.out.println("Message " + new String(mqttMessage.getPayload()));
                }

                @Override
                public void deliveryComplete(IMqttDeliveryToken iMqttDeliveryToken) {}
            });

            client.connect();
            client.subscribe(topic);
            System.out.println("Subscribed to: " + topic);
        } catch (MqttException e) {
            e.printStackTrace();
        }
    }
}
