package com.project.ecommerce.ownerDao;

import com.project.ecommerce.entity.Owner;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OwnerDAO extends JpaRepository<Owner, Integer> {}
