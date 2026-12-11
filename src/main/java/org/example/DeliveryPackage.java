package org.example;

public class DeliveryPackage {
         String location;
         int distance;
         double packValue;
         String deliveryDate;

    public DeliveryPackage(String location, int distance, double packValue, String deliveryDate) {
        this.location = location;
        this.distance = distance;
        this.packValue = packValue;
        this.deliveryDate = deliveryDate;
    }

    public String getLocation() {
        return location;
    }

    public int getDistance() {
        return distance;
    }

    public double getPackValue() {
        return packValue;
    }

    public String getDeliveryDate() {
        return deliveryDate;
    }
}
