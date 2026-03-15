package ro.ces.duplicationdemo.service;

import ro.ces.duplicationdemo.model.PersonRecord;

public class EmployeeOnboardingService {
    public String onboard(PersonRecord employee) {
        validateEmployee(employee);
        return "Employee " + employee.getName() + " onboarded successfully.";
    }

    private void validateEmployee(PersonRecord employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null.");
        }
        if (employee.getId() == null || employee.getId().trim().isEmpty()) {
            throw new IllegalArgumentException("Employee id is mandatory.");
        }
        if (employee.getName() == null || employee.getName().trim().length() < 3) {
            throw new IllegalArgumentException("Employee name must have at least 3 characters.");
        }
        if (employee.getEmail() == null || !employee.getEmail().contains("@") || !employee.getEmail().contains(".")) {
            throw new IllegalArgumentException("Employee email is invalid.");
        }
        if (employee.getPhone() == null || employee.getPhone().replace(" ", "").length() < 10) {
            throw new IllegalArgumentException("Employee phone is invalid.");
        }
        if (employee.getCity() == null || employee.getCity().trim().isEmpty()) {
            throw new IllegalArgumentException("Employee city is mandatory.");
        }
    }
}