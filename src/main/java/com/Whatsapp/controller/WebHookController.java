package com.Whatsapp.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Whatsapp.Dto.Response.ApiResponse;
import com.Whatsapp.model.MessageRequest;
import com.Whatsapp.model.MessageResponse;
import com.Whatsapp.service.ChatBotService;

@RestController
@RequestMapping("/webhook")
public class WebHookController {
      
	private ChatBotService serv;

	public WebHookController(ChatBotService serv) {
		this.serv = serv;
	}
	@PostMapping
	public ApiResponse<MessageResponse> messageReceive(@RequestBody MessageRequest request){
		System.out.println("Incoming message from " + request.getSender() + ": " + request.getMessage());

        String reply = serv.getReply(request.getMessage());

        MessageResponse response = new MessageResponse(reply);

        return new ApiResponse<>(response, "Message processed successfully");
	}
	
	
}
