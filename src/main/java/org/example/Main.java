package org.example;

import org.example.objects.Car;
import org.example.objects.Product;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Car car = new Car();
        Product reloj = new Product("Reloj", BigDecimal.valueOf(2000000.0), 5);
        Product ropa = new Product("Ropa", BigDecimal.valueOf(340000.0), 2);
        car.add(reloj);
        car.add(ropa);
        car.show();
        System.out.println("Total:" + car.total());

    }
}