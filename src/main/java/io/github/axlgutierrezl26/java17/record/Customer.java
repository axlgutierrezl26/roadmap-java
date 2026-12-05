package io.github.axlgutierrezl26.java17.record;

import java.time.LocalDate;
import java.util.Objects;

public class Customer {

    private final Long id;
    private final String name;
    private final LocalDate birthDate;
    private final boolean status;

    public Customer(Long id, String name, LocalDate birthDate, boolean status) {
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public boolean isStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", birthDate=" + birthDate +
                ", status=" + status +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Customer customer = (Customer) o;
        return status == customer.status && Objects.equals(id, customer.id) && Objects.equals(name, customer.name) && Objects.equals(birthDate, customer.birthDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, birthDate, status);
    }
}
