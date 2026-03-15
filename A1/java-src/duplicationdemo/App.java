package ro.ces.duplicationdemo;

import java.util.Arrays;
import java.util.List;
import ro.ces.duplicationdemo.model.LineItem;
import ro.ces.duplicationdemo.model.PersonRecord;
import ro.ces.duplicationdemo.service.CustomerRegistrationService;
import ro.ces.duplicationdemo.service.EmployeeOnboardingService;
import ro.ces.duplicationdemo.service.InventoryCsvExporter;
import ro.ces.duplicationdemo.service.OrderBillingService;
import ro.ces.duplicationdemo.service.OrderCsvExporter;
import ro.ces.duplicationdemo.service.ReturnBillingService;
import ro.ces.duplicationdemo.service.SubscriptionBillingService;
import ro.ces.duplicationdemo.service.SupplierCsvExporter;
import ro.ces.duplicationdemo.service.SupplierOnboardingService;

public class App {
    public static void main(String[] args) {
        PersonRecord person = new PersonRecord("P-100", "Ana Popescu", "ana.popescu@example.com", "0712 000 111", "Cluj-Napoca");

        List<LineItem> items = Arrays.asList(
                new LineItem("Laptop stand", 120.0, 2),
                new LineItem("Mechanical keyboard", 85.0, 3));

        System.out.println(new CustomerRegistrationService().register(person));
        System.out.println(new SupplierOnboardingService().onboard(person));
        System.out.println(new EmployeeOnboardingService().onboard(person));

        System.out.println(new OrderBillingService().createInvoice(items));
        System.out.println(new SubscriptionBillingService().createInvoice(items));
        System.out.println(new ReturnBillingService().createInvoice(items));

        List<String[]> rows = Arrays.asList(
                new String[] {"order", "O-101", "Laptop stand", "240.00"},
                new String[] {"order", "O-102", "Mechanical keyboard", "255.00"});

        System.out.println(new OrderCsvExporter().export(rows));
        System.out.println(new SupplierCsvExporter().export(rows));
        System.out.println(new InventoryCsvExporter().export(rows));
    }
}