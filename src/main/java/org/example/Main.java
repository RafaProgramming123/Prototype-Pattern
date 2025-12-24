package org.example;


public class Main {

    public static void main(String[] args) {

        ServicePackage postPaid = new ServicePackage("post-paid");
        postPaid.addService(new VoiceService(500, 500, 30, 3.9, 0, 0));
        postPaid.addService(new SmsService(0, 50, 4.9));
        postPaid.addService(new DataService(300, 5, 100, 4.0, 100, 50));
        postPaid.addService(new RoamingService(true, 1.5, "EU"));

        ServicePackage prePaid = new ServicePackage("pre-paid");
        prePaid.addService(new VoiceService(0, 0, 60, 6.9, 6.9, 60));
        prePaid.addService(new SmsService(0, 0, 5.0));

        PackageFactory.addPrototype(postPaid);
        PackageFactory.addPrototype(prePaid);

        ServicePackage p1 = PackageFactory.findAndClone("post-paid");
        ServicePackage p2 = PackageFactory.findAndClone("pre-paid");

        System.out.println("Package: " + p1.getPackageName());
        p1.listServices();
        System.out.println("Total: " + p1.packagePrice());

        System.out.println();

        System.out.println("Package: " + p2.getPackageName());
        p2.listServices();
        System.out.println("Total: " + p2.packagePrice());
    }
}
