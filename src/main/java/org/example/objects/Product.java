package org.example.objects;

import java.math.BigDecimal;

public class Product {
    private String nombre;
    private BigDecimal price;
    private Integer stock;

    public Product() {
    }

    public Product(String nombre, BigDecimal price, Integer stock) {
        this.nombre = nombre;
        this.price = price;
        this.stock = stock;
    }

    public void vender(Integer amount) {
        if(amount <= 0 || amount > stock) {
            System.out.println("¡Error con la cantidad solicitada!");
        } else {
            stock -= amount;
        }
    }

    //sobrescribimos el metodo toString heredado de Object para imprimir la data del objeto
    @Override
    public String toString() {
        return """
                Nombre: %s
                Precio: %s
                Cantidad: %s
                """.formatted(nombre, price.toString(), stock.toString());
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal precio) {
        this.price = precio;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }
}
