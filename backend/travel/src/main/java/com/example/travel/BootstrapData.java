package com.example.travel;

import com.example.travel.dao.CustomerRepository;
import com.example.travel.dao.DivisionRepository;
import com.example.travel.entities.Customer;
import com.example.travel.entities.Division;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

@Component
public class BootstrapData implements CommandLineRunner {
    private final CustomerRepository customerRepository;
    private final DivisionRepository divisionRepository;

    public BootstrapData(CustomerRepository customerRepository, DivisionRepository divisionRepository) {
        this.customerRepository = customerRepository;
        this.divisionRepository = divisionRepository;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        // Skip if customers already exist
        if (customerRepository.count() > 0) {
            return;
        }

        // Create customers
        Division barryDiv = divisionRepository.findById(4L).orElseThrow();
        Division bruceDiv = divisionRepository.findById(38L).orElseThrow();
        Division irisDiv = divisionRepository.findById(101L).orElseThrow();
        Division maryjaneDiv = divisionRepository.findById(46L).orElseThrow();
        Division peterDiv = divisionRepository.findById(101L).orElseThrow();

        createCustomer("Barry", "Allen", "1956 Showcase Drive Apt 4", "90001", "(555)555-5555", barryDiv);
        createCustomer("Bruce", "Wayne", "1007 Mountain Drive", "10021", "(666)666-6666", bruceDiv);
        createCustomer("Iris", "West", "700 Hamilton Street", "90001", "(777)777-7777", irisDiv);
        createCustomer("Maryjane", "Watson", "410 Chelsea Street", "07008", "(888)888-8888", maryjaneDiv);
        createCustomer("Peter", "Parker", "43-1 46th Street", "07030", "(999)999-9999", peterDiv);
    }

    private void createCustomer(String firstName, String lastName, String address,
                                String postal_code, String phone, Division division) {
        Customer customer = new Customer();
        customer.setFirstName(firstName);
        customer.setLastName(lastName);
        customer.setAddress(address);
        customer.setPostal_code(postal_code);  // Changed to match your entity
        customer.setPhone(phone);
        customer.setDivision(division);
        customer.setCreate_date(new Date());   // Set current date
        customer.setLast_update(new Date());   // Set current date
        customerRepository.save(customer);
    }
}