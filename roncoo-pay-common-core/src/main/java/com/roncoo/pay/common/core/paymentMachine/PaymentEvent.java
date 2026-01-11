package com.roncoo.pay.common.core.paymentMachine;

import com.roncoo.pay.common.core.statusMachine.BaseEvent;

public enum PaymentEvent implements BaseEvent {

    PAY_CREATE("PAY_CREATE", "支付创建"),
    PAY_PROCESS("PAY_PROCESS", "支付发起"),
    PAY_SUCCESS("PAY_SUCCESS", "支付成功"),
    PAY_FAIL("PAY_FAIL", "支付失败");

    private String event;
    private String description;

    PaymentEvent(String event, String description) {
        this.event = event;
        this.description = description;
    }

}
