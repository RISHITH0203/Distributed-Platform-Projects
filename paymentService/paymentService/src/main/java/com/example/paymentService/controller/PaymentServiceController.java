package com.example.paymentService.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.paymentService.model.PaymentRequest;
import com.example.paymentService.service.PaymentService;
import java.util.Map;
@RestController
@RequestMapping("/api/pay")
public class PaymentServiceController {
	@Autowired
	private PaymentService paymentService;
	@PostMapping("/pay-now")
	public ResponseEntity<Map<String, Object>> payNow(
	        @RequestBody PaymentRequest request) {
	    return ResponseEntity.ok(paymentService.payNow(request));
	}


}
