package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.Entity.Intern;
import com.example.demo.repository.InternRepository;

@RestController
public class InternController {

    @Autowired
    private InternRepository repository;

    // GET ALL
    @GetMapping("/getAllIntern")
    public List<Intern> getAllIntern() {
        return repository.findAll();
    }

    // GET BY ID
    @GetMapping("/getAllIntern/{id}")
    public Intern getInternById(@PathVariable int id) {
        Optional<Intern> intern = repository.findById(id);
        return intern.orElse(null);
    }

    // ADD
    @PostMapping("/addIntern")
    public String addIntern(@RequestBody Intern intern) {
        repository.save(intern);
        return "Intern added successfully";
    }

    // UPDATE
    @PutMapping("/updateIntern/{id}")
    public String updateIntern(@PathVariable int id,
                               @RequestBody Intern updatedIntern) {

        Optional<Intern> optional = repository.findById(id);

        if (optional.isPresent()) {
            Intern intern = optional.get();

            intern.setName(updatedIntern.getName());
            intern.setSalary(updatedIntern.getSalary());

            repository.save(intern);

            return "Intern updated successfully";
        }

        return "Intern not found";
    }

    // DELETE BY ID
    @DeleteMapping("/deleteIntern/{id}")
    public String deleteIntern(@PathVariable int id) {

        if (repository.existsById(id)) {
            repository.deleteById(id);
            return "Intern deleted successfully";
        }

        return "Intern not found";
    }

    // DELETE ALL
    @DeleteMapping("/deleteAllIntern")
    public String deleteAllIntern() {
        repository.deleteAll();
        return "All interns deleted";
    }
}