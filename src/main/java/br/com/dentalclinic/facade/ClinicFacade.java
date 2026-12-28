package br.com.dentalclinic.facade;

import br.com.dentalclinic.singleton.ClinicConfig;
import br.com.dentalclinic.strategy.PaymentStrategy;

public class ClinicFacade {

    public void scheduleAppointment(String patient) {
        System.out.println("Clinic: " +
            ClinicConfig.getInstance().getClinicName());

        System.out.println("Appointment scheduled for: " + patient);
    }

    public void processPayment(PaymentStrategy strategy, double amount) {
        strategy.pay(amount);
    }
}
