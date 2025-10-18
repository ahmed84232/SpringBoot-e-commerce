package com.project.ecommerce.companyDao;

import com.project.ecommerce.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CompanyDAO extends JpaRepository<Company, Integer> {}
