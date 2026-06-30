package com.example.demo.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Intern;

public interface InternRepository extends JpaRepository<Intern, Integer> {

}