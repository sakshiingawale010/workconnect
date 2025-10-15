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

import com.BWorkConnect.BackEnd.model.Worker;
import com.BWorkConnect.BackEnd.service.WorkerService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/api/")
public class WorkerController {
	
	@Autowired
	private WorkerService es;
	
	// GET all employees
    @GetMapping("/workers")
    public List<Worker> getallemps() {
    	List<Worker>ls=es.getAll();
		return ls;
    }
    
    @PostMapping("/workers")
	public ResponseEntity<Worker> addem (@Valid @RequestBody Worker e)
	{
    	Worker em=es.insert(e);
		return new ResponseEntity<Worker>(em,HttpStatus.CREATED);
	}
	
	@DeleteMapping("/workers/{workerid}")
	public ResponseEntity<Void>del(@PathVariable("workerid")int workerid)
	{
		es.delete(workerid);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	}
	
	@PutMapping("/workers/{workerid}")
	public ResponseEntity<Worker>update(@PathVariable("workerid")int workerid,@Valid @RequestBody Worker emp)
	{
		Worker em=es.update(workerid,emp);
		return new ResponseEntity<Worker>(em,HttpStatus.OK);
	}
	
	@GetMapping("/workers/{workerid}")
	public ResponseEntity<Worker>search(@PathVariable("workerid")int workerid)
	{
		Worker em=es.search(workerid);
		return new ResponseEntity<Worker>(em,HttpStatus.OK);
	}
	
	@GetMapping("/workers/{email}/{password}")
	public ResponseEntity<List<Worker>>login(@PathVariable("email")String email,@PathVariable("password")String password)
	{
		List<Worker> em=es.login(email,password);
		return new ResponseEntity<List<Worker>>(em,HttpStatus.OK);
	}
	
	@GetMapping("/workers/{email}")
	public ResponseEntity<Worker>searchByEmail(@PathVariable("email")String email)
	{
		Worker em=es.searchByEmail(email);
		return new ResponseEntity<Worker>(em,HttpStatus.OK);
	}
	@GetMapping("/workers/{serviceCategory}")
	public ResponseEntity<Worker>findByCategory(@PathVariable("workerid")String category)
	{
		Worker em=es.findByCategory(category);
		return new ResponseEntity<Worker>(em,HttpStatus.OK);
	}
	
}	