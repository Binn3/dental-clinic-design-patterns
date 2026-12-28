package br.com.dentalclinic.singleton;

public final class ClinicConfig {

    private static final ClinicConfig INSTANCE = new ClinicConfig();

    private final String clinicName = "Dental Clinic";

    private ClinicConfig() {
    }

    public static ClinicConfig getInstance() {
        return INSTANCE;
    }

    public String getClinicName() {
        return clinicName;
    }
}
