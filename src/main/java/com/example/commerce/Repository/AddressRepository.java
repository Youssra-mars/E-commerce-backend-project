package com.example.commerce.Repository;

import com.example.commerce.Entities.Address;
import org.springframework.data.jpa.repository.JpaRepository;

    public interface AddressRepository extends JpaRepository<Address, Long> {
}
