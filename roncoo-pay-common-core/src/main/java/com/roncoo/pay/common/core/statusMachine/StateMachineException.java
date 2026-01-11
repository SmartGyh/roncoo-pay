package com.roncoo.pay.common.core.statusMachine;

import com.roncoo.pay.common.core.paymentMachine.PaymentEvent;
import com.roncoo.pay.common.core.paymentMachine.PaymentStatus;

public class StateMachineException extends Exception{
    public StateMachineException(PaymentStatus status, PaymentEvent enent, String exceptionMsg) {
    }
}
