package org.example;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class LogisticApp {
  public List<DeliveryPackage> loadFromClasspath(String fileName) {

    List<DeliveryPackage> deliveries = new ArrayList<>();
    InputStream is = getClass().getClassLoader().getResourceAsStream(fileName);
    if (is == null) {
      throw new RuntimeException("file not found");
    }
    try (Scanner scanner = new Scanner(is)) {
      while (scanner.hasNextLine()) {
        String line = scanner.nextLine().trim();
        if (!line.isEmpty()) {
          String[] parts = line.split(",");
          deliveries.add(
              new DeliveryPackage(
                  parts[0].trim(),
                  Integer.parseInt(parts[1].trim()),
                  Double.parseDouble(parts[2].trim()),
                  parts[3].trim()));
        }
      }
    }
    return deliveries;
  }

  public Map<String, List<DeliveryPackage>> getDeliveries(List<DeliveryPackage> deliveries) {
    return deliveries.stream()
        .collect(Collectors.groupingBy(d -> d.getLocation() + "_" + d.getDeliveryDate()));
  }

  public double calcGroupValue(List<DeliveryPackage> group) {
    return group.stream().mapToDouble(DeliveryPackage::getPackValue).sum();
  }

  public double calcGroupRevenue(List<DeliveryPackage> group) {
    return group.get(0).getDistance() * 1.0;
  }

  public void processDeliveries(List<DeliveryPackage> deliveries) throws InterruptedException {
    Map<String, List<DeliveryPackage>> groups = getDeliveries(deliveries);
    List<Thread> threads = new ArrayList<>();

    double totalPackValue = 0;
    double totalRevenue = 0;
    for (List<DeliveryPackage> group : groups.values()) {
      String Location = group.get(0).getLocation();
      String date = group.get(0).getDeliveryDate();
      int distance = group.get(0).getDistance();

      totalPackValue += calcGroupValue(group);
      totalRevenue += calcGroupRevenue(group);

      Thread deliveryThread =
          new Thread(
              () -> {
                try {
                  Thread.sleep(distance * 1000L);
                  System.out.println(
                      "Delivering for: "
                          + Location
                          + " on date: "
                          + date
                          + " in "
                          + distance
                          + " seconds");
                } catch (InterruptedException e) {
                  Thread.currentThread().interrupt();
                }
              });
      deliveryThread.start();
      threads.add(deliveryThread);
    }
    for (Thread t : threads) {
      t.join();
    }
    System.out.println("Total pack value: " + totalPackValue);
    System.out.println("Total revenue: " + totalRevenue);
  }
}
