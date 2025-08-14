package com.hotel.controller;

import java.util.Map;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.binary.Hex;
import org.json.JSONObject;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;

@RestController
@RequestMapping("/api/payment")
public class RazorpayPaymentController {

	// Replace with your Razorpay Test Key ID and Secret
	private static final String RAZORPAY_KEY_ID = "rzp_test_R5850KNs4OQFui";
	private static final String RAZORPAY_KEY_SECRET = "HmG441qws2bnZaPXGscjBBwQ";

	/**
	 * Create Razorpay Order
	 */
	@PostMapping("/create-order")
	public String createOrder(@RequestBody Map<String, Object> data) throws Exception {
		int amount = Integer.parseInt(data.get("amount").toString());

		RazorpayClient client = new RazorpayClient(RAZORPAY_KEY_ID, RAZORPAY_KEY_SECRET);

		JSONObject orderRequest = new JSONObject();
		orderRequest.put("amount", amount * 100); // Amount in paise
		orderRequest.put("currency", "INR");
		orderRequest.put("receipt", "txn_" + System.currentTimeMillis());

		Order order = client.orders.create(orderRequest);
		return order.toString(); // JSON response for Postman
	}

	/**
	 * Verify Payment Signature
	 */
	@PostMapping("/verify")
	public String verifyPayment(@RequestBody Map<String, String> data) throws Exception {
		String orderId = data.get("razorpay_order_id");
		String paymentId = data.get("razorpay_payment_id");
		String signature = data.get("razorpay_signature");

		String payload = orderId + "|" + paymentId;
		String expectedSignature = hmacSHA256(payload, RAZORPAY_KEY_SECRET);

		return expectedSignature.equals(signature) ? "Payment Verified" : "Invalid Signature";
	}

	/**
	 * HMAC SHA256 Helper
	 */
	private String hmacSHA256(String data, String secret) throws Exception {
		Mac sha256_HMAC = Mac.getInstance("HmacSHA256");
		SecretKeySpec secret_key = new SecretKeySpec(secret.getBytes(), "HmacSHA256");
		sha256_HMAC.init(secret_key);
		return new String(Hex.encodeHex(sha256_HMAC.doFinal(data.getBytes())));
	}
}
