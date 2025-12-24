package org.example;

public class RoamingService extends BasicService {

    private boolean roamingEnabled;
    private double roamingPriceMultiplier;
    private String supportedZones;

    public RoamingService(boolean roamingEnabled,
                          double roamingPriceMultiplier,
                          String supportedZones) {

        super("Roaming", 0.0);
        this.roamingEnabled = roamingEnabled;
        this.roamingPriceMultiplier = roamingPriceMultiplier;
        this.supportedZones = supportedZones;
    }

    @Override
    public BasicService clone() {
        return new RoamingService(
                roamingEnabled,
                roamingPriceMultiplier,
                supportedZones
        );
    }
}

