package com.BWorkConnect.BackEnd.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.BWorkConnect.BackEnd.Repository.WorkerRepository;
import com.BWorkConnect.BackEnd.exception.ResourceNotFoundException;
import com.BWorkConnect.BackEnd.model.Worker;

@Service
public class WorkerServiceImpl implements WorkerService {

    @Autowired
    @Qualifier("workrepo")
    private WorkerRepository workrepo;

    @Override
    public Worker insert(Worker w) {
        return workrepo.save(w);
    }

    @Override
    public void delete(int workerid) {
        Worker w = workrepo.findById(workerid).orElseThrow(() -> new ResourceNotFoundException("Worker not found with id " + workerid));
        workrepo.deleteById(workerid);
    }

    @Override
    public Worker update(int workerid, Worker w) {
        Worker wkup = workrepo.findById(workerid).orElseThrow(() -> new ResourceNotFoundException("Worker not found with id " + workerid));
        wkup.setName(w.getName());
        wkup.setEmail(w.getEmail());
        wkup.setPhoneNumber(w.getPhoneNumber());
        wkup.setPassword(w.getPassword());
        wkup.setCategory(w.getCategory());
        wkup.setYearsOfExperience(w.getYearsOfExperience());
        wkup.setRate(w.getRate());
        wkup.setPhoto(w.getPhoto());

        return workrepo.save(wkup);
    }

    @Override
    public Worker search(int workerid) {
        Worker wkup = workrepo.findById(workerid).orElseThrow(() -> new ResourceNotFoundException("Worker not found with id " + workerid));
        return wkup;
    }

    @Override
    public List<Worker> getAll() {
    	
        return workrepo.findAll();
    }

    @Override
    public List<Worker> login(String email, String password) {
        return workrepo.findAllByEmailAndPassword(email, password);
    }

    @Override
    public Worker searchByEmail(String email) {
        return workrepo.findByEmail(email);
    }

    @Override
    public Worker findByCategory(String category) {
        return workrepo.findByCategory(category);
    }
}
