package org.example;


import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main(String[] args)throws InterruptedException{
        LogisticApp logisticApp = new LogisticApp();

        List<DeliveryPackage> deliveries = logisticApp.loadFromClasspath("deliveries.csv");
        logisticApp.processDeliveries(deliveries);

    }

    }

