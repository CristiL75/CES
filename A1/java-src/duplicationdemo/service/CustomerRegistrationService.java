package ro.ces.duplicationdemo.service;

import ro.ces.duplicationdemo.model.PersonRecord;

public class CustomerRegistrationService {
    public String register(PersonRecord customer) {
        validateCustomer(customer);
        return "Customer " + customer.getName() + " registered successfully.";
    }

    private void validateCustomer(PersonRecord customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null.");
        }
        if (customer.getId() == null || customer.getId().trim().isEmpty()) {
            throw new IllegalArgumentException("Customer id is mandatory.");
        }
        if (customer.getName() == null || customer.getName().trim().length() < 3) {
            throw new IllegalArgumentException("Customer name must have at least 3 characters.");
        }
        if (customer.getEmail() == null || !customer.getEmail().contains("@") || !customer.getEmail().contains(".")) {
            throw new IllegalArgumentException("Customer email is invalid.");
        }
        if (customer.getPhone() == null || customer.getPhone().replace(" ", "").length() < 10) {
            throw new IllegalArgumentException("Customer phone is invalid.");
        }
        if (customer.getCity() == null || customer.getCity().trim().isEmpty()) {
            throw new IllegalArgumentException("Customer city is mandatory.");
        }
    }
}