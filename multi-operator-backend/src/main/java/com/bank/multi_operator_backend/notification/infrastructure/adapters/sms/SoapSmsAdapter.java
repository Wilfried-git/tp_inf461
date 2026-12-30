package com.bank.multi_operator_backend.notification.infrastructure.adapters.sms;

import com.bank.multi_operator_backend.notification.domain.NotificationSender;
import com.bank.multi_operator_backend.notification.domain.models.NotificationChannel;
import com.bank.multi_operator_backend.notification.domain.models.NotificationMessage;
import com.bank.multi_operator_backend.notification.domain.models.NotificationResult;

public class SoapSmsAdapter implements NotificationSender {

    @Override
    public NotificationChannel getChannel() {
        return NotificationChannel.SMS;
    }

    @Override
    public NotificationResult send(NotificationMessage message) {
        String soapPayload = "<soap:Envelope><to>" + message.destination()
                + "</to><body>" + message.body() + "</body></soap:Envelope>";
        System.out.println("[HTTP POST SOAP -> Provider B] " + soapPayload);
        return NotificationResult.success(getChannel(), message.destination());
    }
}