package com.kafka.consumer.service;
import com.kafka.consumer.model.Payment;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {

    private  String message;
    @KafkaListener(topics="govind",groupId = "govind-group")
    public void getPayment(Payment payment){
        message=payment + " got the payment details from kafka server !!";
        System.out.println("payment details : "+payment);
    }
    public String getPayment(){
        return message;
    }
}
