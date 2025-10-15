package com.BWorkConnect.BackEnd.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.BWorkConnect.BackEnd.Repository.CustomerRepository;
import com.BWorkConnect.BackEnd.exception.ResourceNotFoundException;
import com.BWorkConnect.BackEnd.model.Customer;

@Service
public class CustomerServiceImpl implements CustomerService {
	@Autowired
	@Qualifier("custrepo")
	private CustomerRepository custrepo;
	@Override
	public Customer insert(Customer c) {
		// TODO Auto-generated method stub
		return custrepo.save(c);
	}

	@Override
	public void delete(int custid) {
		Customer c=custrepo.findById(custid).orElseThrow(()->new ResourceNotFoundException("Customer not found with id "+custid));
		custrepo.deleteById(custid);
	}

	@Override
	public Customer update(int custid, Customer c) {
		Customer ctmr=custrepo.findById(custid).orElseThrow(()->new ResourceNotFoundException("Customer not found with id "+custid));
		ctmr.setAddress(c.getAddress());
		ctmr.setCity(c.getCity());
		ctmr.setName(c.getName());
		ctmr.setPassword(c.getPassword());
		ctmr.setPhoneNumber(c.getPhoneNumber());
		ctmr.setEmail(c.getEmail());
		return custrepo.save(ctmr);
		
	}

	@Override
	public Customer search(int custid) {
		Customer ctmr=custrepo.findById(custid).orElseThrow(()->new ResourceNotFoundException("Customer not found with id "+custid));
		return ctmr;
	}

	@Override
	public List<Customer> getAll() {
		// TODO Auto-generated method stub
		return custrepo.findAll();
	}

	@Override
	public List<Customer> login(String email, String passsword) {
		// TODO Auto-generated method stub
		return custrepo.findAllByEmailAndPassword(email, passsword);
	}

	@Override
	public Customer findByEmail(String email) {
		// TODO Auto-generated method stub
		return custrepo.findByEmail(email);
	}

}
