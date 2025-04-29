package uk.ac.york.eng2.products.dto;

import io.micronaut.serde.annotation.Serdeable;

import java.util.Map;

@Serdeable
public class PricingResponseDTO {
    private Map<String, Double> unitPrices;
    private double total;

    public PricingResponseDTO(Map<String, Double> unitPrices, double total) {
        this.unitPrices = unitPrices;
        this.total = total;
    }

    public Map<String, Double> getUnitPrices() {
        return unitPrices;
    }

    public void setUnitPrices(Map<String, Double> unitPrices) {
        this.unitPrices = unitPrices;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }
}
