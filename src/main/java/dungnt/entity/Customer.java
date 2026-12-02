package dungnt.entity;

import dungnt.util.ValidationUtils;

public class Customer {
    private int id;
    private String name;
    private String phone;
    private String address;
    private String email;

    public Customer(int id, String name, String phone, String address, String email) {
        this.id = ValidationUtils.requirePositive(id, "ID");
        this.name = ValidationUtils.requireNonBlank(name, "Name");
        this.phone = ValidationUtils.requireValidPhone(ValidationUtils.requireNonBlank(phone, "Phone"));
        this.address = ValidationUtils.requireNonBlank(address, "Address");
        this.email = ValidationUtils.requireValidEmail(ValidationUtils.requireNonBlank(email, "Email"));
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Customer{" + "id=" + id + ", name='" + name + '\'' + ", phone='" + phone + '\'' + ", address='" + address + '\'' + ", email='" + email + '\'' + '}';
    }
}
