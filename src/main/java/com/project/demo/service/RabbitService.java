package com.project.demo.service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class RabbitService {
@RabbitListener(queues="QU1")
public void affichage(String msg) {
	System.out.print("message reçu :"+msg);
	
}
}
