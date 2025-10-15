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

import com.BWorkConnect.BackEnd.model.Admin;
import com.BWorkConnect.BackEnd.service.AdminService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/api/")
public class AdminController {
	
	@Autowired
	private AdminService es;
	
	// GET all employees
    @GetMapping("/admin")
    public List<Admin> getallemps() {
    	List<Admin>ls=es.getAll();
		return ls;
    }
    
    @PostMapping("/admin")
	public ResponseEntity<Admin> addem (@Valid @RequestBody Admin e)
	{
    	Admin em=es.insert(e);
		return new ResponseEntity<Admin>(em,HttpStatus.CREATED);
	}
	
	@DeleteMapping("/admin/{adminid}")
	public ResponseEntity<Void>del(@PathVariable("adminid")int adminid)
	{
		es.delete(adminid);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	}
	
	@PutMapping("/admin/{adminid}")
	public ResponseEntity<Admin>update(@PathVariable("adminid")int adminid,@Valid @RequestBody Admin emp)
	{
		Admin em=es.update(adminid,emp);
		return new ResponseEntity<Admin>(em,HttpStatus.OK);
	}
	
	@GetMapping("/admin/{adminid}")
	public ResponseEntity<Admin>search(@PathVariable("adminid")int adminid)
	{
		Admin em=es.search(adminid);
		return new ResponseEntity<Admin>(em,HttpStatus.OK);
	}
	
	@GetMapping("/admin/{email}/{password}")
	public ResponseEntity<List<Admin>>login(@PathVariable("email")String email,@PathVariable("password")String password)
	{
		List<Admin> em=es.login(email,password);
		return new ResponseEntity<List<Admin>>(em,HttpStatus.OK);
	}
	
}
