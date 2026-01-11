package com.roncoo.pay.domain;

import com.roncoo.pay.common.core.paymentMachine.PaymentEvent;
import com.roncoo.pay.common.core.paymentMachine.PaymentModel;
import com.roncoo.pay.common.core.statusMachine.StateMachineException;

public class PaymentDomainServiceImpl implements PaymentDomainService{

    public void notify(String paymentId) {
        PaymentModel paymentModel = loadPaymentModelByPaymentId(paymentId);

        try {
            paymentModel.transferStatusByEvent(PaymentEvent.PAY_SUCCESS);
            savePaymentModel(paymentModel);
        } catch (StateMachineException e) {
            // deal with StateMachineException
        } catch (Exception e) {
            // deal with exception
        }
    }

    public PaymentModel loadPaymentModelByPaymentId(String paymentId){
        return new PaymentModel();
    }

    public void savePaymentModel(PaymentModel paymentModel) {
        // save
    }

}
