package com.BWorkConnect.BackEnd.service;

import java.util.List;
import com.BWorkConnect.BackEnd.model.BookingForm;

public interface BookingFormService {
    BookingForm insert(BookingForm bf);
    void delete(int bookingid);
    BookingForm update(int bookingid, BookingForm bf);
    BookingForm search(int bookingid);
    List<BookingForm> getAll();
    BookingForm findByEmail(String email); 
}
