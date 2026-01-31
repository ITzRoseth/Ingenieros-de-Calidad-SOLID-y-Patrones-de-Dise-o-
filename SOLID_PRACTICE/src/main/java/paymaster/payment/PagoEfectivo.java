package paymaster.payment;

public class PagoEfectivo implements MetodoPago {

    @Override
    public void realizarPago(double amount) {
        System.out.println("Pago en efectivo realizado por $" + amount);
    }
}
