package com.BWorkConnect.BackEnd.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import com.BWorkConnect.BackEnd.Repository.BookingRepository;
import com.BWorkConnect.BackEnd.exception.ResourceNotFoundException;
import com.BWorkConnect.BackEnd.model.BookingForm;

@Service
public class BookingFormServiceImpl implements BookingFormService {

    @Autowired
    @Qualifier("bookrepo")
    private BookingRepository bookrepo;

    @Override
    public BookingForm insert(BookingForm bf) {
        return bookrepo.save(bf);
    }

    @Override
    public void delete(int bookingid) {
        BookingForm bf = bookrepo.findById(bookingid)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id " + bookingid));
        bookrepo.deleteById(bookingid);
    }

    @Override
    public BookingForm update(int bookingid, BookingForm bf) {
        BookingForm bkf = bookrepo.findById(bookingid)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id " + bookingid));

        bkf.setWorkerName(bf.getWorkerName());
        bkf.setService(bf.getService());
        bkf.setDate(bf.getDate());
        bkf.setTime(bf.getTime());
        bkf.setAddress(bf.getAddress());
        bkf.setPinCode(bf.getPinCode());
        bkf.setPayment(bf.getPayment());
        bkf.setEmail(bf.getEmail());

        return bookrepo.save(bkf);
    }

    @Override
    public BookingForm search(int bookingid) {
        return bookrepo.findById(bookingid)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id " + bookingid));
    }

    @Override
    public List<BookingForm> getAll() {
        return bookrepo.findAll();
    }

    @Override
    public BookingForm findByEmail(String email) {  
        return bookrepo.findByEmail(email);         
    }
}
