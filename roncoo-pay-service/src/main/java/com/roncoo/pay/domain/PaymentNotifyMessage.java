package com.roncoo.pay.domain;

import com.roncoo.pay.common.core.paymentMachine.PaymentModel;
import lombok.Data;

@Data
public class PaymentNotifyMessage {
    private String paymentId;
    private PaymentModel paymentModel;
}
