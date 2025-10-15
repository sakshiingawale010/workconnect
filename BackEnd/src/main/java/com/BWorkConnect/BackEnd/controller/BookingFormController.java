package com.BWorkConnect.BackEnd.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.BWorkConnect.BackEnd.model.BookingForm;
import com.BWorkConnect.BackEnd.service.BookingFormService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/api/")
public class BookingFormController {

    @Autowired
    private BookingFormService es;
    // GET all bookings
    @GetMapping("/bookingform")
    public List<BookingForm> getAllBookings() {
        return es.getAll();
    }

    // POST - add new booking
    @PostMapping("/bookingform")
    public ResponseEntity<BookingForm> addBooking(@Valid @RequestBody BookingForm booking) {
        BookingForm savedBooking = es.insert(booking);
        return new ResponseEntity<>(savedBooking, HttpStatus.CREATED);
    }

    // DELETE by bookingid
    @DeleteMapping("/bookingform/{bookingid}")
    public ResponseEntity<Void> deleteBooking(@PathVariable("bookingid") int bookingid) {
        es.delete(bookingid);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    // PUT - update booking
    @PutMapping("/bookingform/{bookingid}")
    public ResponseEntity<BookingForm> updateBooking(
            @PathVariable("bookingid") int bookingid,
            @Valid @RequestBody BookingForm booking) {

        BookingForm updatedBooking = es.update(bookingid, booking);
        return new ResponseEntity<>(updatedBooking, HttpStatus.OK);
    }

    // GET - search by bookingid
    @GetMapping("/bookingform/id/{bookingid}")
    public ResponseEntity<BookingForm> searchById(@PathVariable("bookingid") int bookingid) {
        BookingForm booking = es.search(bookingid);
        return new ResponseEntity<>(booking, HttpStatus.OK);
    }

    // ✅ GET - search by email (fixed)
    @GetMapping("/bookingform/email/{email}")
    public ResponseEntity<BookingForm> findByEmail(@PathVariable("email") String email) {
        BookingForm booking = es.findByEmail(email);
        return new ResponseEntity<>(booking, HttpStatus.OK);
    }
}
