package com.project.ecommerce.controller;
import com.project.ecommerce.entity.Owner;
import com.project.ecommerce.ownerDao.OwnerDAO;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/owner")
public class OwnerAPI {

    private final OwnerDAO ownerDAO;

    public OwnerAPI(OwnerDAO ownerDAO) {
        this.ownerDAO = ownerDAO;
    }

    @PostMapping("/")
    public Owner addOwner(@RequestBody Owner owner) {
        ownerDAO.save(owner);
        return owner;
    }

    @GetMapping("/")
    public List<Owner> getOwners() {
        return ownerDAO.findAll();
    }

    @GetMapping("/{id}")
    public Owner getOwner(@PathVariable int id) {

        Optional<Owner> result = ownerDAO.findById(id);
        Owner owner = null;
        if (result.isPresent()) {owner = result.get();}

        if (owner == null) {
            throw new RuntimeException("Owner with id " + id + " not found");
        }
        return owner;
    }

    @DeleteMapping("/{id}")
    public void deleteOwner(@PathVariable int id) {
        ownerDAO.deleteById(id);

    }
}
