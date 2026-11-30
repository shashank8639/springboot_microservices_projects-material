package com.one2one.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.one2one.model.Address;

public interface AddressRepository extends JpaRepository<Address, Long> {

}
