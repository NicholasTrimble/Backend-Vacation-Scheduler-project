package com.example.travel.config;

import com.example.travel.entities.*;
import com.example.travel.dao.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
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
        if (customerRepository.count() <= 1) {
            System.out.println("Loading sample customer data...");
            loadSampleData();
        } else {
            System.out.println("Customer data already present. Skipping DataLoader.");
        }
    }

    private void loadSampleData() {
        Optional<Country> usaOptional = countryRepository.findById(1L);
        if (usaOptional.isEmpty()) {
            System.out.println("USA not found");
            return;
        }

        Country usa = usaOptional.get();

        Division newYork = divisionRepository.findById(31L).orElse(null);
        Division california = divisionRepository.findById(4L).orElse(null);
        Division florida = divisionRepository.findById(9L).orElse(null);

        if (newYork == null || california == null || florida == null) {
            System.out.println("One or more divisions not found.");
            return;
        }

        Customer peter = createCustomer("Peter", "Parker", "123 Main St", "11375", "(555)555-0001", newYork);
        Customer maryJane = createCustomer("Mary", "Watson", "20 Ingram St", "11375", "(555)555-0002", newYork);
        Customer bruce = createCustomer("Bruce", "Wayne", "1007 Mountain Dr", "33004", "(555)555-0003", florida);
        Customer barry = createCustomer("Barry", "Allen", "1818 Fast Lane", "90001", "(555)555-0004", california);
        Customer iris = createCustomer("Iris", "West", "1818 Fast Lane", "90001", "(555)555-0005", california);

        customerRepository.saveAll(List.of(peter, maryJane, bruce, barry, iris));

        System.out.println("Sample customer data loaded.");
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
