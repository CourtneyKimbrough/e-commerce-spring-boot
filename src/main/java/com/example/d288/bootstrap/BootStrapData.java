package com.example.d288.bootstrap;

import com.example.d288.dao.CustomerRepository;
import com.example.d288.dao.DivisionRepository;
import com.example.d288.entities.Customer;
import com.example.d288.entities.Division;
import jakarta.persistence.Column;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BootStrapData implements CommandLineRunner {
    private final CustomerRepository customerRepository;
    private final DivisionRepository divisionRepository;

    public BootStrapData(CustomerRepository customerRepository, DivisionRepository divisionRepository) {
        this.customerRepository = customerRepository;
        this.divisionRepository = divisionRepository;
    }

    private Customer createCustomer(String firstName, String lastName, String address, String postal_code, String phone, Long divisionId) {
        Customer newCustomer = new Customer();
        newCustomer.setFirstName(firstName);
        newCustomer.setLastName(lastName);
        newCustomer.setAddress(address);
        newCustomer.setPostal_code(postal_code);
        newCustomer.setPhone(phone);

        Division division = divisionRepository.findById(divisionId).orElse(null);
        newCustomer.setDivision(division);

        return newCustomer;
    }

    @Override
    public void run(String... args) throws Exception {
        if (this.customerRepository.count() < 2) {
            Customer customer1 = this.createCustomer("Grace", "Owen", "123 Lane", "11111", "(111)111-1111", 2L);
            this.customerRepository.save(customer1);
            Customer customer2 = this.createCustomer("Josh", "White", "123 Drive", "22222", "(222)222-2222", 5L);
            this.customerRepository.save(customer2);
            Customer customer3 = this.createCustomer("Sara", "Caus", "123 Street", "33333", "(333)333-3333", 19L);
            this.customerRepository.save(customer3);
            Customer customer4 = this.createCustomer("Dan", "What", "123 Way", "44444", "(444)444-4444", 34L);
            this.customerRepository.save(customer4);
            Customer customer5 = this.createCustomer("Chloe", "Kim", "123 Canyon", "55555", "(555)555-5555", 36L);
            this.customerRepository.save(customer5);

        }
    }
}
