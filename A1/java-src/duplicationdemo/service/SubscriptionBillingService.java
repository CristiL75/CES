package ro.ces.duplicationdemo.service;

import java.util.List;
import java.util.Locale;
import ro.ces.duplicationdemo.model.LineItem;

public class SubscriptionBillingService {
    public String createInvoice(List<LineItem> items) {
        double subtotal = 0.0;
        for (LineItem item : items) {
            subtotal += item.getUnitPrice() * item.getQuantity();
        }

        double discount = 0.0;
        if (subtotal >= 500) {
            discount = subtotal * 0.10;
        } else if (subtotal >= 250) {
            discount = subtotal * 0.05;
        }

        double shipping = subtotal >= 300 ? 0.0 : 25.0;
        double taxableAmount = subtotal - discount + shipping;
        double vat = taxableAmount * 0.19;
        double total = taxableAmount + vat;

        return String.format(Locale.US,
                "Subscription invoice -> subtotal: %.2f, discount: %.2f, shipping: %.2f, vat: %.2f, total: %.2f",
                subtotal, discount, shipping, vat, total);
    }
}