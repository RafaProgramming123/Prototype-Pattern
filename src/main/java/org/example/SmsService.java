package org.example;

public class SmsService extends BasicService {

    private int freeMessages;
    private double pricePerMessage;

    public SmsService(double subscriptionPrice,
                      int freeMessages,
                      double pricePerMessage) {

        super("SMS", subscriptionPrice);
        this.freeMessages = freeMessages;
        this.pricePerMessage = pricePerMessage;
    }

    @Override
    public BasicService clone() {
        return new SmsService(subscriptionPrice, freeMessages, pricePerMessage);
    }
}

