package br.com.dentalclinic.strategy;

public class PixPayment implements PaymentStrategy {

    @Override
    public void pay(double amount) {
        System.out.printf("PIX payment: R$ %.2f%n", amount);
    }
}
