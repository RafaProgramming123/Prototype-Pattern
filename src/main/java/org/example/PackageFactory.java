package org.example;

import java.util.HashMap;
import java.util.Map;

public class PackageFactory {

    private static Map<String, ServicePackage> packagePrototypes = new HashMap<>();

    public static void addPrototype(ServicePackage prototype) {
        packagePrototypes.put(prototype.getPackageName(), prototype);
    }

    public static ServicePackage findAndClone(String name) {
        ServicePackage prototype = packagePrototypes.get(name);
        if (prototype == null) {
            throw new IllegalArgumentException("Package not found: " + name);
        }
        return prototype.clone();
    }
}
