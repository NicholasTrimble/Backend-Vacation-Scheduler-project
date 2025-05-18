package com.example.travel.config;

import com.example.travel.entities.*;
import com.example.travel.dao.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.List;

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
        if (customerRepository.count() == 0) {
            // 1. Load Countries
            Country usa = new Country();
            usa.setName("United States");
            countryRepository.save(usa);

            // 2. Load Divisions
            Division California = new Division();
            California.setName("California");
            California.setCountry(usa);
            divisionRepository.save(California);

            Division NewYork = new Division();
            NewYork.setName("New York");
            NewYork.setCountry(usa);
            divisionRepository.save(NewYork);

            Division Gotham = new Division();
            Gotham.setName("Gotham");
            Gotham.setCountry(usa);
            divisionRepository.save(Gotham);

            Division CentralCity = new Division();
            CentralCity.setName("Central City");
            CentralCity.setCountry(usa);
            divisionRepository.save(CentralCity);

            // 3. Load 5 Customers (REQUIREMENT I)
            customerRepository.saveAll(List.of(
                    new Customer(null, "Peter", "Parker", "Spiderman@example.com", NewYork),
                    new Customer(null, "Jane", "Watson", "Jane@example.com", NewYork),
                    new Customer(null, "Bruce", "Wayne", "Batman@example.com", Gotham),
                    new Customer(null, "Barry", "Allen", "Flash@example.com", CentralCity),
                    new Customer(null, "Iris", "West", "Iris@example.com", California)
            ));

            // 4. Load Sample Vacation (For Requirement J testing)
            Vacation vacation = new Vacation();
            vacation.setTitle("Hawaiian Getaway");
            vacation.setDescription("7-day luxury vacation");
            vacation.setPrice(new BigDecimal("1999.99"));
            vacationRepository.save(vacation);

            // 5. Load Sample Excursions
            excursionRepository.saveAll(List.of(
                    new Excursion(null, "Snorkeling Tour", new BigDecimal("129.99"), vacation),
                    new Excursion(null, "Volcano Hike", new BigDecimal("79.99"), vacation)
            ));
        }
    }
}