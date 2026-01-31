package paymaster.main;

import paymaster.repository.CloudPaymentRepository;
import paymaster.service.PaymentService;

public class Main {

    public static void main(String[] args) {

        PaymentService service =
                new PaymentService(new CloudPaymentRepository());

        service.checkout(50.0, "EFECTIVO");
        service.checkout(120.0, "TARJETA");
    }
}
