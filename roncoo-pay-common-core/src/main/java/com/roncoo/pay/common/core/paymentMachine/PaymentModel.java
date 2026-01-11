package com.roncoo.pay.common.core.paymentMachine;

import com.roncoo.pay.common.core.paymentMachine.PaymentEvent;
import com.roncoo.pay.common.core.paymentMachine.PaymentStatus;
import com.roncoo.pay.common.core.statusMachine.StateMachineException;

public class PaymentModel {
    private PaymentStatus currentStatus;

    public void transferStatusByEvent(PaymentEvent event) throws StateMachineException {
        PaymentStatus nextStatus = PaymentStatus.getTargetStatus(currentStatus, event);
        if (nextStatus != null) {
            currentStatus = nextStatus;
        } else {
            throw new StateMachineException(currentStatus, event, "状态转换失败");
        }
    }
}
