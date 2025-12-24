package org.example;

public abstract class BasicService {
    protected String serviceName;
    protected double subscriptionPrice;

    public BasicService(String serviceName, double subscriptionPrice) {
        this.serviceName = serviceName;
        this.subscriptionPrice = subscriptionPrice;
    }

    public abstract BasicService clone();

    public double getSubscriptionPrice() {
        return subscriptionPrice;
    }

    public String getServiceName() {
        return serviceName;
    }

}
