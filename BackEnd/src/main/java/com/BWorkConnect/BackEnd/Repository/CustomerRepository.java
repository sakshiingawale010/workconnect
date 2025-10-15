package com.BWorkConnect.BackEnd.Repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.BWorkConnect.BackEnd.model.Customer;

@Repository
@Qualifier("custrepo")
public interface CustomerRepository extends JpaRepository<Customer,Integer> {
	List<Customer> findAllByEmailAndPassword(String email,String password);
	Customer findByEmail(String email);
}
