package org.example.objects;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Car {
    private List<Product> products = new ArrayList<>();

    public void add(Product product) {
        products.add(product);
    }

    public BigDecimal total() {
        //usamos map para obtener los precios de los productos y con reduce realizamos la suma usando add de bigdecimal
        return products.stream().map(Product::getPrice).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void show() {
        products.forEach(p -> System.out.println(p.toString()));
    }

}
