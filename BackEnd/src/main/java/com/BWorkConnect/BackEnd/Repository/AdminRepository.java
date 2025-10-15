package com.BWorkConnect.BackEnd.Repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.BWorkConnect.BackEnd.model.Admin;
import com.BWorkConnect.BackEnd.model.Customer;

@Repository
@Qualifier("admrepo")
public interface AdminRepository extends JpaRepository<Admin,Integer> {
	List<Admin> findAllByEmailAndPassword(String email,String password);

}
