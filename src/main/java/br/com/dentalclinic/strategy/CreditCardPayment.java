package br.com.dentalclinic.strategy;

public class CreditCardPayment implements PaymentStrategy {

    @Override
    public void pay(double amount) {
        System.out.printf("Credit card payment: R$ %.2f%n", amount);
    }
}
