package com.example.demo.Repos;
import org.springframework.data.repository.CrudRepository;

import com.example.demo.Models.Company;

public interface CompanyRepository extends CrudRepository<Company, Long> {

}
