package com.BWorkConnect.BackEnd.service;

import java.util.List;


import com.BWorkConnect.BackEnd.model.Feedback;

public interface FeedbackService {
	Feedback insert(Feedback f);
	void delete(int id);
	Feedback update(int id,Feedback f);
	Feedback search(int id) ;
	List<Feedback>getAll() ;

}
