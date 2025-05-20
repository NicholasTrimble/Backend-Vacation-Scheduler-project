package com.example.travel;

import com.example.travel.dao.CustomerRepository;
import com.example.travel.dao.DivisionRepository;
import com.example.travel.entities.Customer;
import com.example.travel.entities.Division;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class Bootstrap implements CommandLineRunner {
    private final CustomerRepository customerRepository;
    private final DivisionRepository divisionRepository;

    public Bootstrap(CustomerRepository customerRepository, DivisionRepository divisionRepository) {
        this.customerRepository = customerRepository;
        this.divisionRepository = divisionRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        //adds sample customers to the db
        Division barryDiv = divisionRepository.findById(Long.valueOf(4)).orElse(null);
        Division bruceDiv = divisionRepository.findById(Long.valueOf(38)).orElse(null);
        Division irisDiv = divisionRepository.findById(Long.valueOf(101)).orElse(null);
        Division maryjaneDiv = divisionRepository.findById(Long.valueOf(46)).orElse(null);
        Division peterDiv = divisionRepository.findById(Long.valueOf(101)).orElse(null);

        Customer barry = new Customer(Long.valueOf(2), "Barry", "Allen", "1956 Showcase Drive Apt 4", "90001", "(555)555-5555", null, null, barryDiv);
        Customer bruce = new Customer(Long.valueOf(3), "Bruce", "Wayne", "1007 Mountain Drive", "10021", "(666)666-6666", null, null, bruceDiv);
        Customer iris = new Customer(Long.valueOf(4), "Iris", "West", "700 Hamilton Street", "90001", "(777)777-7777", null, null, irisDiv);
        Customer maryjane = new Customer(Long.valueOf(5), "Maryjane", "Watson", "410 Chelsea Street", "07008", "(888)888-8888", null, null, maryjaneDiv);
        Customer peter = new Customer(Long.valueOf(6), "Peter", "Parker", "43-1 46th Street", "07030", "(999)999-9999", null, null, peterDiv);

        customerRepository.save(barry);
        customerRepository.save(bruce);
        customerRepository.save(iris);
        customerRepository.save(maryjane);
        customerRepository.save(peter);

    }
}
