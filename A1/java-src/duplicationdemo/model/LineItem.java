package ro.ces.duplicationdemo.model;

public class LineItem {
    private final String name;
    private final double unitPrice;
    private final int quantity;

    public LineItem(String name, double unitPrice, int quantity) {
        this.name = name;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }
}