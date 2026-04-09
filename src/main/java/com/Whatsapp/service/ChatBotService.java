package com.Whatsapp.service;

import org.springframework.stereotype.Service;

@Service
public class ChatBotService {

	
	public String getReply(String message) {
        if (message == null) return "Invalid message";

        message = message.toLowerCase();

        if (message.equals("hi")) {
            return "Hello";
        } else if (message.equals("bye")) {
            return "Goodbye";
        } else {
            return "I don't understand";
        }
    }
}
