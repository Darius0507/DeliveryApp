package org.example;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class LogisticAppTest {
    @Test
    void loadFromClasspathtest() {
        //given
        LogisticApp logisticApp = new LogisticApp();
        String fileName = "deliveries.csv";

        //when
        List<DeliveryPackage> deliveries = logisticApp.loadFromClasspath(fileName);

        //then
        assertEquals(27, deliveries.size());
        assertEquals("Apahida",deliveries.get(0).getLocation());
    }
    @Test
    void groupingTest(){
        //given
        LogisticApp logisticApp = new LogisticApp();
        List<DeliveryPackage> deliveries = logisticApp.loadFromClasspath("deliveries.csv");

        //when
        Map<String,List<DeliveryPackage>> groups = logisticApp.getDeliveries(deliveries);

        //then
        assertEquals(9,groups.size());
    }

    @Test
    void calculatorTest(){
        //given
        LogisticApp logisticApp = new LogisticApp();
        List<DeliveryPackage> deliveries = List.of(
                new DeliveryPackage("Apahida",15,100.0,"2017-09-01"),
                new DeliveryPackage("Apahida",15,150.0,"2017-09-01")
        );

        //when
        double groupVal=logisticApp.calcGroupValue(deliveries);
        double groupRev = logisticApp.calcGroupRevenue(deliveries);

        //Then
        assertEquals(250.0,groupVal);
        assertEquals(15.0,groupRev);
    }

}
