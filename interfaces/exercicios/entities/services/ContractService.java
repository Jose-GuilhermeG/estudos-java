package exercicios.entities.services;

import exercicios.entities.interfaces.OnlinePaymentService;
import exercicios.entities.models.Contract;
import exercicios.entities.models.Installment;

public class ContractService {

    private final OnlinePaymentService paymentService;

    public ContractService(OnlinePaymentService paymentService) {
        this.paymentService = paymentService;
    }
    
    public void processContract(Contract contract , Integer months){
        Installment installment;
        for(int i = 1 ; i <= months ; i++){ 
            double installmentValue , finalvalue , interestValue;
            installmentValue = contract.getTotalValue() / months;
            interestValue = paymentService.interest(installmentValue, i) + installmentValue;
            finalvalue = paymentService.paymentFee(interestValue) + interestValue;
            installment = new Installment(contract.getDate().plusMonths(i),finalvalue);
            System.out.println(installment.getAmount());
        }
    }
}
