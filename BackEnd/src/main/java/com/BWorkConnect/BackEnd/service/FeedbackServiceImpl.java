package com.BWorkConnect.BackEnd.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.BWorkConnect.BackEnd.Repository.FeedbackRepository;
import com.BWorkConnect.BackEnd.exception.ResourceNotFoundException;
import com.BWorkConnect.BackEnd.model.Feedback;

@Service
public class FeedbackServiceImpl implements FeedbackService {
	@Autowired
    @Qualifier("feedrepo")
    private FeedbackRepository feedrepo;

	@Override
	public Feedback insert(Feedback f) {
		// TODO Auto-generated method stub
		 return feedrepo.save(f);
	}

	@Override
	public void delete(int id) {
        Feedback f = feedrepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Worker not found with id " + id));
        feedrepo.deleteById(id);
		
	}

	@Override
	public Feedback update(int id, Feedback f) {
        Feedback f2 = feedrepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Worker not found with id " + id));
        f2.setBooking(f2.getBooking());
        f2.setComment(f2.getComment());
        f2.setCustomer(f2.getCustomer());
        f2.setRating(f2.getRating());
		return null;
	}

	@Override
	public Feedback search(int id) {
        Feedback f2 = feedrepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Worker not found with id " + id));
		return f2;
	}

	@Override
	public List<Feedback> getAll() {
		// TODO Auto-generated method stub
		return feedrepo.findAll();
	}

}
