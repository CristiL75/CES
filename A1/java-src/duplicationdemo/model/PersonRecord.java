package ro.ces.duplicationdemo.model;

public class PersonRecord {
    private final String id;
    private final String name;
    private final String email;
    private final String phone;
    private final String city;

    public PersonRecord(String id, String name, String email, String phone, String city) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.city = city;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getCity() {
        return city;
    }
}