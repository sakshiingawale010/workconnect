package com.BWorkConnect.BackEnd.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.BWorkConnect.BackEnd.model.Customer;
import com.BWorkConnect.BackEnd.service.CustomerService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/api/")
public class CustomerController {
	
	@Autowired
	private CustomerService es;
	
	// GET all employees
    @GetMapping("/customers")
    public List<Customer> getallemps() {
    	List<Customer>ls=es.getAll();
		return ls;
    }
    
    @PostMapping("/customers")
	public ResponseEntity<Customer> addem (@Valid @RequestBody Customer e)
	{
    	Customer em=es.insert(e);
		return new ResponseEntity<Customer>(em,HttpStatus.CREATED);
	}
	
	@DeleteMapping("/customers/{custid}")
	public ResponseEntity<Void>del(@PathVariable("custid")int custid)
	{
		es.delete(custid);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	}
	
	@PutMapping("/customers/{custid}")
	public ResponseEntity<Customer>update(@PathVariable("custid")int custid,@Valid @RequestBody Customer emp)
	{
		Customer em=es.update(custid,emp);
		return new ResponseEntity<Customer>(em,HttpStatus.OK);
	}
	
	@GetMapping("/customers/{custid}")
	public ResponseEntity<Customer>search(@PathVariable("custid")int custid)
	{
		Customer em=es.search(custid);
		return new ResponseEntity<Customer>(em,HttpStatus.OK);
	}
	
	@GetMapping("/customers/{email}/{password}")
	public ResponseEntity<List<Customer>>login(@PathVariable("email")String emailid,@PathVariable("password")String password)
	{
		List<Customer> em=es.login(emailid,password);
		return new ResponseEntity<List<Customer>>(em,HttpStatus.OK);
	}
	
	@GetMapping("/customers/{email}")
	public ResponseEntity<Customer>findByEmail(@PathVariable("email")String email)
	{
		Customer em=es.findByEmail(email);
		return new ResponseEntity<Customer>(em,HttpStatus.OK);
	}
}	