package io.github.axlgutierrezl26.java17.record;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        Customer customer  = new Customer(Long.parseLong("1"),"Axel", LocalDate.of(1996,8,26),true);
        CustomerRecord customer2  = new CustomerRecord(Long.parseLong("1"),"Axel", LocalDate.of(1996,8,26),true);

        System.out.println(customer);

        System.out.println(customer2);
        System.out.println(customer2.birthDay());
    }
}
