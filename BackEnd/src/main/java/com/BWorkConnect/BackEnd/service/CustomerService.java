package com.BWorkConnect.BackEnd.service;

import java.util.List;

import com.BWorkConnect.BackEnd.model.Customer;

public interface CustomerService {

	Customer insert(Customer c);
	void delete(int custid);
	Customer update(int custid,Customer c);
	Customer search(int custid) ;
	List<Customer>getAll() ;
	List<Customer>login(String email,String passsword );
	Customer findByEmail(String email);
	
}
