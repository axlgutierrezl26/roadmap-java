package io.github.axlgutierrezl26;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {


        Customer customer1 = new Customer(Long.parseLong("1"),"Axel");




        System.out.println("Hello world!");
    }

    static class Customer{
        private Long id;
        private String name;

        public Customer(Long id, String name) {
            this.id = id;
            this.name = name;
        }
    }

    static class Ticket{
        private Long id;
        private String code;
        private Customer customer;
        private LocalDate created;

        public Ticket(Long id, String code, Customer customer, LocalDate created) {
            this.id = id;
            this.code = code;
            this.customer = customer;
            this.created = created;
        }
    }

}