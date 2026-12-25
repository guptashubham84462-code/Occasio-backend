package com.occasio.payment;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.json.JSONObject;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Component;

/**
 * Razorpay SDK adapter only. Callers pass the server-calculated amount in paise.
 * No business decisions here; the service layer decides what an order means.
 * Never log keys, amounts with customer identifiers, or raw provider responses.
 */
@Component
public class RazorpayGateway {

    private final ObjectProvider<RazorpayClient> clientProvider;

    public RazorpayGateway(ObjectProvider<RazorpayClient> clientProvider) {
        this.clientProvider = clientProvider;
    }

    /** Creates an order and returns the provider order ID. */
    public String createOrder(long amountPaise, String currency, String receipt) {
        RazorpayClient client = clientProvider.getIfAvailable();
        if (client == null) {
            throw new IllegalStateException("Razorpay is not configured. Set RAZORPAY_KEY_ID and RAZORPAY_KEY_SECRET.");
        }
        JSONObject request = new JSONObject();
        request.put("amount", amountPaise);
        request.put("currency", currency);
        request.put("receipt", receipt);
        request.put("payment_capture", 1);
        try {
            Order order = client.orders.create(request);
            return order.get("id").toString();
        } catch (RazorpayException e) {
            throw new IllegalStateException("Razorpay order creation failed", e);
        }
    }
}
