package com.kafka.producer.service;

import com.kafka.producer.model.Payment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {
    @Autowired
    private KafkaTemplate<String, Payment> kafkaTemplate; // key -> String , Type-Payment

    public String sendPayment(Payment payment){
        kafkaTemplate.send("govind", "payment", payment); // topic -> govind , key -> payment , data -> payment
        return "Payment details sent to kakfa server !!";
    }
}
