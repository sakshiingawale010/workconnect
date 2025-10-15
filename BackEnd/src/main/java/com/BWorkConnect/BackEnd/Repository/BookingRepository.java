package com.BWorkConnect.BackEnd.Repository;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.BWorkConnect.BackEnd.model.BookingForm;

@Repository
@Qualifier("bookrepo")
public interface BookingRepository extends JpaRepository<BookingForm, Integer> {

    BookingForm findByEmail(String email); 
}
