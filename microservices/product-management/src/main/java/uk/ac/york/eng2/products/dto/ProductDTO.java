package uk.ac.york.eng2.products.dto;

import io.micronaut.serde.annotation.Serdeable;
import uk.ac.york.eng2.products.domain.OrdersByDay;

import java.util.Set;

@Serdeable
public class ProductDTO {
    private Long id;
    private String name;
    private double unitPrice;
    private Set<String> tags;
    private Set<OrdersByDay> orders;

    public Set<OrdersByDay> getOrders() {
        return orders;
    }

    public void setOrders(Set<OrdersByDay> orders) {
        this.orders = orders;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public Set<String> getTags() {
        return tags;
    }

    public void setTags(Set<String> tags) {
        this.tags = tags;
    }
}