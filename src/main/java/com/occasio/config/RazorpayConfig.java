package com.occasio.config;

import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnExpression;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RazorpayConfig {

    /** Created only when a key id is configured, so local runs work without Razorpay keys. */
    @Bean
    @ConditionalOnExpression("'${occasio.razorpay.key-id:}' != ''")
    public RazorpayClient razorpayClient(@Value("${occasio.razorpay.key-id}") String keyId,
                                         @Value("${occasio.razorpay.key-secret}") String keySecret)
            throws RazorpayException {
        return new RazorpayClient(keyId, keySecret);
    }
}
