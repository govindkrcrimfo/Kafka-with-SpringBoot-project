package com.kafka.producer.controller;

import com.kafka.producer.model.Payment;
import com.kafka.producer.service.KafkaService;
import org.apache.kafka.common.protocol.types.Field;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/kafka")
public class KafkaController {
    @Autowired
    private KafkaService kafkaService;

    @PostMapping("/doPayment")
    public ResponseEntity<String> doPayment(@RequestBody Payment payment){
        String response=kafkaService.sendPayment(payment);
        return new ResponseEntity<String>(response, HttpStatus.OK);
    }
}
