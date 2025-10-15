package com.BWorkConnect.BackEnd.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.BWorkConnect.BackEnd.Repository.AdminRepository;
import com.BWorkConnect.BackEnd.exception.ResourceNotFoundException;
import com.BWorkConnect.BackEnd.model.Admin;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    @Qualifier("admrepo")
    private AdminRepository adminrepo;

    @Override
    public Admin insert(Admin a) {
        return adminrepo.save(a);
    }

    @Override
    public void delete(int adminid) {
        Admin admdel = adminrepo.findById(adminid)
                .orElseThrow(() -> new ResourceNotFoundException("Admin not found with id " + adminid));
        adminrepo.deleteById(adminid);
    }

    @Override
    public Admin update(int adminid, Admin a) {
        Admin admup = adminrepo.findById(adminid)
                .orElseThrow(() -> new ResourceNotFoundException("Admin not found with id " + adminid));

        admup.setName(a.getName());
        admup.setEmail(a.getEmail());
        admup.setPassword(a.getPassword());

        return adminrepo.save(admup);
    }

    @Override
    public Admin search(int adminid) {
    	 Admin admup = adminrepo.findById(adminid)
                 .orElseThrow(() -> new ResourceNotFoundException("Admin not found with id " + adminid));
    	 return admup;
    }

    @Override
    public List<Admin> getAll() {
        return adminrepo.findAll();
    }

    @Override
    public List<Admin> login(String email, String password) 
    {
        return adminrepo.findAllByEmailAndPassword(email, password);
    }
}
