package org.example;

public class DataService extends BasicService {

    private int freeDataSize;
    private int billingUnitSize;
    private double pricePerUnit;
    private int maxDownloadSpeed;
    private int maxUploadSpeed;

    public DataService(double subscriptionPrice,
                       int freeDataSize,
                       int billingUnitSize,
                       double pricePerUnit,
                       int maxDownloadSpeed,
                       int maxUploadSpeed) {

        super("Data", subscriptionPrice);
        this.freeDataSize = freeDataSize;
        this.billingUnitSize = billingUnitSize;
        this.pricePerUnit = pricePerUnit;
        this.maxDownloadSpeed = maxDownloadSpeed;
        this.maxUploadSpeed = maxUploadSpeed;
    }

    @Override
    public BasicService clone() {
        return new DataService(
                subscriptionPrice,
                freeDataSize,
                billingUnitSize,
                pricePerUnit,
                maxDownloadSpeed,
                maxUploadSpeed
        );
    }
}

