package paymaster.service;

import paymaster.factory.PaymentFactory;
import paymaster.payment.MetodoPago;
import paymaster.repository.IPaymentRepository;

public class PaymentService {

    private IPaymentRepository repository;

    // Inyección por constructor
    public PaymentService(IPaymentRepository repository) {
        this.repository = repository;
    }

    public void checkout(double amount, String type) {

        MetodoPago payment = PaymentFactory.createPayment(type);
        payment.realizarPago(amount);

        repository.saveTransaction(
                "Monto: " + amount + ", Tipo: " + type
        );
    }
}
