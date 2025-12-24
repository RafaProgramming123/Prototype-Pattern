package org.example;

import java.util.ArrayList;
import java.util.List;

public class ServicePackage {

    private String packageName;
    private List<BasicService> services = new ArrayList<>();

    public ServicePackage(String packageName) {
        this.packageName = packageName;
    }

    public void addService(BasicService service) {
        services.add(service);
    }

    public String getPackageName() {
        return packageName;
    }

    public ServicePackage clone() {
        ServicePackage copy = new ServicePackage(packageName);
        for (BasicService service : services) {
            copy.addService(service.clone());
        }
        return copy;
    }

    public double packagePrice() {
        double total = 0;
        for (BasicService s : services) {
            total += s.getSubscriptionPrice();
        }
        return total;
    }

    public void listServices() {
        int i = 1;
        for (BasicService s : services) {
            System.out.println(i++ + ". " + s.getServiceName()
                    + " " + s.getSubscriptionPrice());
        }
    }
}
