package com.BWorkConnect.BackEnd.service;

import java.util.List;


import com.BWorkConnect.BackEnd.model.Worker;

public interface WorkerService {
	Worker insert(Worker w);
	void delete(int workerid);
	Worker update(int workerid,Worker w);
	Worker search(int workerid) ;
	List<Worker>getAll() ;
	List<Worker>login(String email,String passsword );
	Worker searchByEmail(String email);
	Worker findByCategory(String category);
}