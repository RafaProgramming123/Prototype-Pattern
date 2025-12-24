package org.example;

public class VoiceService extends BasicService{

    private double freeMinutesValue;
    private int billingUnitSeconds;
    private double pricePerMinute;
    private double pricePerCall;
    private int freeSecondsInCall;


    public VoiceService(double subscriptionPrice,
                        double freeMinutesValue,
                        int billingUnitSeconds,
                        double pricePerMinute,
                        double pricePerCall,
                        int freeSecondsInCall) {

        super("Voice", subscriptionPrice);
        this.freeMinutesValue = freeMinutesValue;
        this.billingUnitSeconds = billingUnitSeconds;
        this.pricePerMinute = pricePerMinute;
        this.pricePerCall = pricePerCall;
        this.freeSecondsInCall = freeSecondsInCall;
    }

    @Override
    public BasicService clone() {
        return new VoiceService(
                subscriptionPrice,
                freeMinutesValue,
                billingUnitSeconds,
                pricePerMinute,
                pricePerCall,
                freeSecondsInCall
        );
    }


}
