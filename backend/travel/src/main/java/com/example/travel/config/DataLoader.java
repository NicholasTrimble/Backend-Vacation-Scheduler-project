package com.example.travel.config;

import com.example.travel.entities.*;
import com.example.travel.dao.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Component
public class DataLoader implements CommandLineRunner {

    private final CustomerRepository customerRepository;
    private final CountryRepository countryRepository;
    private final DivisionRepository divisionRepository;

    public DataLoader(CustomerRepository customerRepository,
                      CountryRepository countryRepository,
                      DivisionRepository divisionRepository) {
        this.customerRepository = customerRepository;
        this.countryRepository = countryRepository;
        this.divisionRepository = divisionRepository;
    }

    @Override
    public void run(String... args) {
        // Only load if no additional customers exist (other than the default John Doe)
        if (customerRepository.count() <= 1) {
            loadSampleData();
        }
    }

    private void loadSampleData() {
        // 1. Find existing country (U.S should exist from your SQL script)
        Optional<Country> usaOptional = countryRepository.findById(1L);
        if (usaOptional.isEmpty()) {
            return; // Exit if country not found
        }
        Country usa = usaOptional.get();

        // 2. Find existing divisions by their IDs from your SQL script
        Division newYork = divisionRepository.findById(31L).orElse(null);
        Division california = divisionRepository.findById(4L).orElse(null);
        Division florida = divisionRepository.findById(9L).orElse(null);

        // Verify all divisions exist
        if (newYork == null || california == null || florida == null) {
            return; // Exit if any division not found
        }

        // 3. Create and save customers
        Customer peter = createCustomer("Peter", "Parker", "123 Main St, Queens", "11375", "(555)555-0001", newYork);
        Customer maryJane = createCustomer("Mary", "Watson", "20 Ingram St", "11375", "(555)555-0002", newYork);
        Customer bruce = createCustomer("Bruce", "Wayne", "1007 Mountain Dr", "33004", "(555)555-0003", florida);
        Customer barry = createCustomer("Barry", "Allen", "1818 Fast Lane", "90001", "(555)555-0004", california);
        Customer iris = createCustomer("Iris", "West", "1818 Fast Lane", "90001", "(555)555-0005", california);

        customerRepository.saveAll(List.of(peter, maryJane, bruce, barry, iris));
    }

    private Customer createCustomer(String firstName, String lastName, String address,
                                    String postalCode, String phone, Division division) {
        Customer customer = new Customer();
        customer.setFirstName(firstName);
        customer.setLastName(lastName);
        customer.setAddress(address);
        customer.setPostalCode(postalCode);
        customer.setPhone(phone);
        customer.setDivision(division);
        return customer;
    }
}