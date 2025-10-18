package com.project.ecommerce.controller;

import com.project.ecommerce.companyDao.CompanyDAO;
import com.project.ecommerce.entity.Company;
import com.project.ecommerce.entity.CompanyOwnerDTO;
import com.project.ecommerce.entity.Owner;
import com.project.ecommerce.ownerDao.OwnerDAO;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/company")
public class CompanyAPI {

    private final CompanyDAO companyDAO;
    private final OwnerDAO ownerDAO;

    public CompanyAPI(CompanyDAO companyDAO,OwnerDAO ownerDAO) {
        this.companyDAO = companyDAO;
        this.ownerDAO = ownerDAO;
    }

    @PostMapping("/")
    public Company addCompany(@RequestBody Company company) {
        companyDAO.save(company);
        return company;
    }

    @PostMapping("/owner")
    @Transactional
    public Company associateCompanyToOwner(@RequestBody CompanyOwnerDTO companyOwnerDTO) {

        int companyId = companyOwnerDTO.getCompanyId();
        int ownerId = companyOwnerDTO.getOwnerId();

        Optional<Owner> owner = ownerDAO.findById(ownerId);
        Optional<Company> company = companyDAO.findById(companyId);

        Company tempCompany = null;
        if (owner.isPresent() && company.isPresent()) {

            tempCompany = company.get();
            Owner tempOwner = owner.get();

            tempCompany.setOwner(tempOwner);
            tempOwner.setCompany(tempCompany);

            companyDAO.save(tempCompany);

        } else if (owner.isEmpty() && company.isEmpty()) {

            System.out.println("No owner or company found");

        } else {

            if (owner.isEmpty()) {

                System.out.println("No owner found");

            } else {

                System.out.println("No company found");

            }

        }
        return tempCompany;
    }

    @GetMapping("/")
    public List<Company> getCompanies() {
        return companyDAO.findAll();
    }

    @GetMapping("/{id}")
    public Company getCompany(@PathVariable int id) {

        Optional<Company> result = companyDAO.findById(id);
        Company theCompany = null;
        if (result.isPresent()) {
            theCompany = result.get();
        }

        if (theCompany == null) {

            throw new RuntimeException("Company with id " + id + " not found");
        }

        return theCompany;
    }

    @DeleteMapping("/{id}")
    public void deleteCompany(@PathVariable int id) {
        companyDAO.deleteById(id);
    }


}
