package br.com.dentalclinic;

import br.com.dentalclinic.facade.ClinicFacade;
import br.com.dentalclinic.strategy.PixPayment;
import br.com.dentalclinic.strategy.CreditCardPayment;

public class Main {

    public static void main(String[] args) {

        ClinicFacade clinic = new ClinicFacade();

        clinic.scheduleAppointment("John Smith");
        clinic.processPayment(new PixPayment(), 350.00);

        clinic.scheduleAppointment("Mary Johnson");
        clinic.processPayment(new CreditCardPayment(), 850.00);
    }
}
