package com.example.travel.config;

import com.example.travel.entities.*;
import com.example.travel.dao.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.Arrays;

@Component
public class DataLoader implements CommandLineRunner {
    private final CustomerRepository customerRepository;
    private final CountryRepository countryRepository;
    private final DivisionRepository divisionRepository;
    private final VacationRepository vacationRepository;
    private final ExcursionRepository excursionRepository;

    public DataLoader(CustomerRepository customerRepository,
                      CountryRepository countryRepository,
                      DivisionRepository divisionRepository,
                      VacationRepository vacationRepository,
                      ExcursionRepository excursionRepository) {
        this.customerRepository = customerRepository;
        this.countryRepository = countryRepository;
        this.divisionRepository = divisionRepository;
        this.vacationRepository = vacationRepository;
        this.excursionRepository = excursionRepository;
    }

    @Override
    public void run(String... args) {
        // Load Countries
        Country usa = new Country();
        usa.setName("United States");
        countryRepository.save(usa);

        // Load Divisions
        Division california = new Division();
        california.setName("California");
        california.setCountry(usa);
        divisionRepository.save(california);

        // Load Customers
        Customer customer1 = new Customer();
        customer1.setFirstName("John");
        customer1.setLastName("Doe");
        customer1.setEmail("john@example.com");
        customer1.setDivision(california);
        customerRepository.save(customer1);

        // Add 4 more customers similarly...

        // Load Vacations
        Vacation beachVacation = new Vacation();
        beachVacation.setTitle("Beach Getaway");
        beachVacation.setDescription("Relaxing beach vacation");
        beachVacation.setPrice(new BigDecimal("999.99"));
        beachVacation.setImageUrl("beach.jpg");
        vacationRepository.save(beachVacation);

        // Load Excursions
        Excursion snorkeling = new Excursion();
        snorkeling.setTitle("Snorkeling Adventure");
        snorkeling.setPrice(new BigDecimal("89.99"));
        snorkeling.setImageUrl("snorkel.jpg");
        snorkeling.setVacation(beachVacation);
        excursionRepository.save(snorkeling);
    }
}