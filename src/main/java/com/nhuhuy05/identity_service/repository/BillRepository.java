package com.nhuhuy05.identity_service.repository;

import com.nhuhuy05.identity_service.entity.Bill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BillRepository extends JpaRepository<Bill, Integer> {
    List<Bill> findByUser_Username(String username);
    List<Bill> findByUser_Id(String Id);

}