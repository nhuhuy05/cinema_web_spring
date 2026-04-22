package com.nhuhuy05.identity_service.repository;

import com.nhuhuy05.identity_service.entity.Branch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BranchRepository extends JpaRepository<Branch, Integer> {
    boolean existsByName(String name);
}
