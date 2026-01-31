package paymaster.payment;

public class PagoTarjeta implements MetodoPago {

    @Override
    public void realizarPago(double amount) {
        System.out.println("Pago con tarjeta realizado por $" + amount);
    }
}
