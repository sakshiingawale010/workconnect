package com.BWorkConnect.BackEnd.Repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.BWorkConnect.BackEnd.model.Worker;

@Repository
@Qualifier("workrepo")
public interface WorkerRepository extends JpaRepository<Worker,Integer> {
	List<Worker> findAllByEmailAndPassword(String email,String password);
	Worker findByEmail(String email);
	Worker findByCategory(String category);
}
