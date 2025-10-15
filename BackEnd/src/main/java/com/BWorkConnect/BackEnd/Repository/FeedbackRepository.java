package com.BWorkConnect.BackEnd.Repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.BWorkConnect.BackEnd.model.Feedback;


@Repository
@Qualifier("feedrepo")
public interface FeedbackRepository  extends JpaRepository<Feedback,Integer> {
	
}