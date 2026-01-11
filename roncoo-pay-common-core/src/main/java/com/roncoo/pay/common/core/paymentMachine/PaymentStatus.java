package com.roncoo.pay.common.core.paymentMachine;

import com.roncoo.pay.common.core.statusMachine.BaseStatus;
import com.roncoo.pay.common.core.statusMachine.StatusMachine;

public enum PaymentStatus implements BaseStatus {
    INIT("INIT", "初始化"),
    PAYING("PAYING", "支付中"),
    SUCCESS("SUCCESS", "支付成功"),
    FAIL("FAIL", "支付失败");

    private String status;
    private String description;

    PaymentStatus(String status, String description) {
        this.status = status;
        this.description = description;
    }

    private static final StatusMachine<PaymentStatus, PaymentEvent> STATUS_MACHINE = new StatusMachine<>();

    static {
        STATUS_MACHINE.accept(null, PaymentEvent.PAY_CREATE, PaymentStatus.INIT);
        STATUS_MACHINE.accept(PaymentStatus.INIT, PaymentEvent.PAY_PROCESS, PaymentStatus.PAYING);
        STATUS_MACHINE.accept(PaymentStatus.PAYING, PaymentEvent.PAY_SUCCESS, PaymentStatus.SUCCESS);
        STATUS_MACHINE.accept(PaymentStatus.PAYING, PaymentEvent.PAY_FAIL, PaymentStatus.FAIL);
    }

    public static PaymentStatus getTargetStatus(PaymentStatus sourceStatus,PaymentEvent event) {
        return STATUS_MACHINE.getTargetStatus(sourceStatus, event);
    }

}
