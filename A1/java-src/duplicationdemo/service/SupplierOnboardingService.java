package ro.ces.duplicationdemo.service;

import ro.ces.duplicationdemo.model.PersonRecord;

public class SupplierOnboardingService {
    public String onboard(PersonRecord supplier) {
        validateSupplier(supplier);
        return "Supplier " + supplier.getName() + " onboarded successfully.";
    }

    private void validateSupplier(PersonRecord supplier) {
        if (supplier == null) {
            throw new IllegalArgumentException("Supplier cannot be null.");
        }
        if (supplier.getId() == null || supplier.getId().trim().isEmpty()) {
            throw new IllegalArgumentException("Supplier id is mandatory.");
        }
        if (supplier.getName() == null || supplier.getName().trim().length() < 3) {
            throw new IllegalArgumentException("Supplier name must have at least 3 characters.");
        }
        if (supplier.getEmail() == null || !supplier.getEmail().contains("@") || !supplier.getEmail().contains(".")) {
            throw new IllegalArgumentException("Supplier email is invalid.");
        }
        if (supplier.getPhone() == null || supplier.getPhone().replace(" ", "").length() < 10) {
            throw new IllegalArgumentException("Supplier phone is invalid.");
        }
        if (supplier.getCity() == null || supplier.getCity().trim().isEmpty()) {
            throw new IllegalArgumentException("Supplier city is mandatory.");
        }
    }
}